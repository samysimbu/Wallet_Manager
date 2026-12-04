package com.meenakshilab.walletmanager

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.net.Uri
import androidx.core.content.edit
import androidx.core.net.toUri
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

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

    /** Serialises the whole app data set into an in-memory SQLite backup file. */
    fun buildBackupBytes(context: Context): ByteArray {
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

        val bytes = dbFile.readBytes()
        dbFile.delete()
        return bytes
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
                        if ((uri != null) && (bytes != null)) {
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

    private fun exportDate(millis: Long): String =
        SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date(millis))

    private fun exportTime(millis: Long): String =
        SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date(millis))

    private fun transactionRows(context: Context, walletId: String? = null): List<List<String>> {
        val json = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString("transactions", "[]") ?: "[]"
        val array = org.json.JSONArray(json)
        val items = mutableListOf<org.json.JSONObject>()
        for (i in 0 until array.length()) {
            val o = array.getJSONObject(i)
            if (!walletId.isNullOrBlank() && o.optString("wallet") != walletId) continue
            items.add(o)
        }
        items.sortBy { it.optLong("date") }
        val rows = mutableListOf<List<String>>()
        rows.add(listOf("DATE", "TIME", "TYPE", "AMOUNT", "NOTE", "CATAGORY", "SUB CATAGORY"))
        items.forEach { o ->
            val millis = o.optLong("date")
            rows.add(
                listOf(
                    exportDate(millis),
                    exportTime(millis),
                    if (o.optBoolean("income")) "Income" else "Expense",
                    o.optDouble("amount").toString(),
                    o.optString("note"),
                    o.optString("category"),
                    o.optString("subcategory"),
                ),
            )
        }
        return rows
    }

    private fun debtRows(context: Context, walletId: String? = null): List<List<String>> {
        val json = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString("debts", "[]") ?: "[]"
        val array = org.json.JSONArray(json)
        val items = mutableListOf<org.json.JSONObject>()
        for (i in 0 until array.length()) {
            val o = array.getJSONObject(i)
            if (!walletId.isNullOrBlank() && o.optString("walletId") != walletId) continue
            items.add(o)
        }
        items.sortBy { it.optLong("dateMillis") }
        val rows = mutableListOf<List<String>>()
        rows.add(listOf("DATE", "TIME", "NAME", "PLACE", "CONTACT NO", "KIND", "AMOUNT", "INTEREST", "DESCRIPTION", "SETTLED"))
        items.forEach { o ->
            val millis = o.optLong("dateMillis")
            rows.add(
                listOf(
                    exportDate(millis),
                    exportTime(millis),
                    o.optString("name"),
                    o.optString("place"),
                    o.optString("contact"),
                    o.optString("kind"),
                    o.optDouble("amount").toString(),
                    o.optDouble("interest").toString(),
                    o.optString("description"),
                    o.optBoolean("settled").toString(),
                ),
            )
        }
        return rows
    }

    fun exportTransactions(context: Context, target: Uri, excel: Boolean, walletId: String? = null) {
        val rows = transactionRows(context, walletId)
        val text = if (excel) buildExcelXml(rows) else buildCsv(rows)
        val out = getOutputStream(context, target) ?: error("Could not open output stream for URI: $target")
        out.use { it.write(text.toByteArray(Charsets.UTF_8)) }
    }

    private fun ooxmlNs(path: String) = buildString {
        append("http")
        append(':')
        append('/')
        append('/')
        append(path)
    }

    /** Writes a real Office Open XML (.xlsx) workbook without any external dependencies. */
    fun exportTransactionsXlsx(context: Context, target: Uri, walletId: String? = null) {
        val txRows = transactionRows(context, walletId)
        val debtTxRows = debtRows(context, walletId)
        val out = getOutputStream(context, target) ?: error("Could not open output stream for URI: $target")
        out.use { stream ->
            ZipOutputStream(stream).use { zip ->
                fun add(name: String, content: String) {
                    zip.putNextEntry(ZipEntry(name))
                    zip.write(content.toByteArray(Charsets.UTF_8))
                    zip.closeEntry()
                }
                fun sheetXml(rows: List<List<String>>): String {
                    val sheet = StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n")
                    sheet.append("<worksheet xmlns=\"")
                    sheet.append(ooxmlNs("schemas.openxmlformats.org/spreadsheetml/2006/main"))
                    sheet.append("\"><sheetData>")
                    rows.forEachIndexed { rowIndex, row ->
                        sheet.append("<row r=\"${rowIndex + 1}\">")
                        row.forEachIndexed { colIndex, value ->
                            val ref = "${('A'.code + colIndex).toChar()}${rowIndex + 1}"
                            sheet.append("<c r=\"$ref\" t=\"inlineStr\"><is><t xml:space=\"preserve\">${escapeXml(value)}</t></is></c>")
                        }
                        sheet.append("</row>")
                    }
                    sheet.append("</sheetData></worksheet>")
                    return sheet.toString()
                }
                val typesNs = ooxmlNs("schemas.openxmlformats.org/package/2006/content-types")
                val relNs = ooxmlNs("schemas.openxmlformats.org/package/2006/relationships")
                val officeRelNs = ooxmlNs("schemas.openxmlformats.org/officeDocument/2006/relationships")
                val mainNs = ooxmlNs("schemas.openxmlformats.org/spreadsheetml/2006/main")
                add(
                    "[Content_Types].xml",
                    "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n<Types xmlns=\"$typesNs\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/><Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/><Override PartName=\"/xl/worksheets/sheet2.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/><Override PartName=\"/xl/styles.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml\"/></Types>",
                )
                add(
                    "_rels/.rels",
                    """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="$relNs"><Relationship Id="rId1" Type="$officeRelNs/officeDocument" Target="xl/workbook.xml"/></Relationships>""",
                )
                add(
                    "xl/workbook.xml",
                    """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<workbook xmlns="$mainNs" xmlns:r="$officeRelNs"><sheets><sheet name="Transactions" sheetId="1" r:id="rId1"/><sheet name="Debt Transactions" sheetId="2" r:id="rId2"/></sheets></workbook>""",
                )
                add(
                    "xl/_rels/workbook.xml.rels",
                    """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="$relNs"><Relationship Id="rId1" Type="$officeRelNs/worksheet" Target="worksheets/sheet1.xml"/><Relationship Id="rId2" Type="$officeRelNs/worksheet" Target="worksheets/sheet2.xml"/><Relationship Id="rId3" Type="$officeRelNs/styles" Target="styles.xml"/></Relationships>""",
                )
                add(
                    "xl/styles.xml",
                    """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<styleSheet xmlns="$mainNs"><fonts count="1"><font><sz val="11"/><name val="Calibri"/></font></fonts><fills count="2"><fill><patternFill patternType="none"/></fill><fill><patternFill patternType="gray125"/></fill></fills><borders count="1"><border><left/><right/><top/><bottom/><diagonal/></border></borders><cellStyleXfs count="1"><xf numFmtId="0" fontId="0" fillId="0" borderId="0"/></cellStyleXfs><cellXfs count="1"><xf numFmtId="0" fontId="0" fillId="0" borderId="0" xfId="0"/></cellXfs></styleSheet>""",
                )
                add("xl/worksheets/sheet1.xml", sheetXml(txRows))
                add("xl/worksheets/sheet2.xml", sheetXml(debtTxRows))
            }
        }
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
