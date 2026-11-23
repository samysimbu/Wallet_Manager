package com.example.walletmanager

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.net.Uri
import androidx.core.content.edit
import androidx.core.net.toUri
import java.io.File
import java.io.InputStream
import java.io.OutputStream

/**
 * Backs up and restores the whole app data set (stored in SharedPreferences) into a real
 * SQLite database file, including icon/avatar image bytes, and exports transactions to
 * Excel-compatible XML or CSV.
 */
object BackupManager {
    private const val PREFS = "wallet_prefs"

    private fun getInputStream(context: Context, uri: Uri): InputStream? {
        return try {
            if (uri.scheme == "file") {
                val path = uri.path ?: return null
                File(path).inputStream()
            } else {
                context.contentResolver.openInputStream(uri)
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun getOutputStream(context: Context, uri: Uri): OutputStream? {
        return try {
            if (uri.scheme == "file") {
                val path = uri.path ?: return null
                val file = File(path)
                file.parentFile?.mkdirs()
                file.outputStream()
            } else {
                context.contentResolver.openOutputStream(uri)
            }
        } catch (_: Exception) {
            null
        }
    }

    fun backupToUri(context: Context, target: Uri) {
        val dbFile = File(context.cacheDir, "wallet_backup_tmp.db")
        if (dbFile.exists()) dbFile.delete()
        SQLiteDatabase.openOrCreateDatabase(dbFile, null).use { db ->
            db.execSQL("CREATE TABLE app_data (\"key\" TEXT PRIMARY KEY, value TEXT)")
            db.execSQL("CREATE TABLE assets (uri TEXT PRIMARY KEY, data BLOB)")
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val values = prefs.all.mapValues { (_, value) -> value.toString() }
            values.forEach { (key, value) ->
                db.execSQL("INSERT INTO app_data (\"key\", value) VALUES (?, ?)", arrayOf(key, value))
            }
            val uris = linkedSetOf<String>()
            values.values.forEach { collectContentUris(it, uris) }
            uris.forEach { uriString ->
                try {
                    val bytes = getInputStream(context, uriString.toUri())?.use { it.readBytes() }
                    bytes?.let {
                        db.execSQL("INSERT OR REPLACE INTO assets (uri, data) VALUES (?, ?)", arrayOf(uriString, it))
                    }
                } catch (_: Exception) {
                    // An icon may have been removed from the gallery; skip it.
                }
            }
        }

        val out = getOutputStream(context, target) ?: error("Could not open output stream for URI: $target")
        out.use { output ->
            dbFile.inputStream().use { input ->
                input.copyTo(output)
            }
        }
        dbFile.delete()
    }

    fun restoreFromUri(context: Context, source: Uri) {
        val tmp = File(context.cacheDir, "wallet_restore_tmp.db")
        if (tmp.exists()) tmp.delete()

        val input = getInputStream(context, source) ?: error("Could not open input stream for URI: $source")
        input.use { inputStream ->
            tmp.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }

        val data = linkedMapOf<String, String>()
        val assets = linkedMapOf<String, ByteArray>()

        SQLiteDatabase.openDatabase(tmp.path, null, SQLiteDatabase.OPEN_READONLY).use { db ->
            db.rawQuery("SELECT \"key\", value FROM app_data", null).use { c ->
                while (c.moveToNext()) {
                    val key = c.getString(0)
                    if (key != null) data[key] = c.getString(1) ?: ""
                }
            }
            try {
                db.rawQuery("SELECT uri, data FROM assets", null).use { c ->
                    while (c.moveToNext()) {
                        val uri = c.getString(0)
                        val bytes = c.getBlob(1)
                        if (uri != null && bytes != null) {
                            assets[uri] = bytes
                        }
                    }
                }
            } catch (_: Exception) {
                // Ignore missing assets table in older backups
            }
        }

        if (data.isEmpty()) {
            tmp.delete()
            error("No data found in backup file")
        }

        val iconDir = File(context.filesDir, "icons").apply { mkdirs() }
        val rewritten = data.mapValues { (_, value) -> rewriteUris(value, assets, iconDir) }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit {
            clear()
            rewritten.forEach { (key, value) -> putString(key, value) }
        }
        tmp.delete()
    }

    fun exportTransactions(context: Context, target: Uri, excel: Boolean) {
        val json = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString("transactions", "[]") ?: "[]"
        val array = org.json.JSONArray(json)
        val rows = mutableListOf<List<String>>()
        rows.add(listOf("ID", "Wallet", "Type", "Amount", "Category", "Subcategory", "Note", "Date"))
        for (i in 0 until array.length()) {
            val o = array.getJSONObject(i)
            rows.add(
                listOf(
                    o.optString("id"),
                    o.optString("wallet"),
                    if (o.optBoolean("income")) "Income" else "Expense",
                    o.optDouble("amount").toString(),
                    o.optString("category"),
                    o.optString("subcategory"),
                    o.optString("note"),
                    o.optLong("date").toString(),
                ),
            )
        }
        val text = if (excel) buildExcelXml(rows) else buildCsv(rows)
        val out = getOutputStream(context, target) ?: error("Could not open output stream for URI: $target")
        out.use { it.write(text.toByteArray(Charsets.UTF_8)) }
    }

    private fun collectContentUris(json: String, out: MutableSet<String>) {
        Regex("\"(content://[^\"]+)\"").findAll(json).forEach { match ->
            out.add(match.groupValues[1].replace("\\/", "/"))
        }
    }

    private fun rewriteUris(json: String, assets: Map<String, ByteArray>, dir: File): String {
        var result = json
        assets.forEach { (uri, bytes) ->
            val file = File(dir, "icon_${uri.hashCode()}.png")
            file.writeBytes(bytes)
            result = result.replace(uri, file.toURI().toString())
        }
        return result
    }

    private fun csvCell(value: String) = "\"" + value.replace("\"", "\"\"") + "\""

    private fun buildCsv(rows: List<List<String>>) =
        rows.joinToString("\r\n") { row -> row.joinToString(",") { csvCell(it) } }

    private fun buildExcelXml(rows: List<List<String>>): String {
        val sb = StringBuilder()
        sb.append("<?xml version=\"1.0\"?>\n")
        sb.append("<Workbook xmlns=\"urn:schemas-microsoft-com:office:spreadsheet\" ")
        sb.append("xmlns:ss=\"urn:schemas-microsoft-com:office:spreadsheet\">\n")
        sb.append("<ss:Worksheet ss:Name=\"Transactions\"><ss:Table>\n")
        rows.forEach { row ->
            sb.append("<ss:Row>")
            row.forEach { cell ->
                sb.append("<ss:Cell><ss:Data ss:Type=\"String\">")
                sb.append(escapeXml(cell))
                sb.append("</ss:Data></ss:Cell>")
            }
            sb.append("</ss:Row>\n")
        }
        sb.append("</ss:Table></ss:Worksheet>\n</Workbook>")
        return sb.toString()
    }

    private fun escapeXml(value: String) = value
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
}
