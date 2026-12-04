package com.meenakshilab.walletmanager

import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.DocumentsContract
import androidx.core.content.ContextCompat
import java.io.File

/**
 * Backup storage helpers.
 *
 * Google Drive is written through the Storage Access Framework (SAF): the system document picker
 * lists Google Drive as a location and returns a writable content URI that we fill with the backup
 * bytes. This needs no OAuth client registration, unlike the Drive REST API.
 *
 * Automatic background backups are written to a "WALLET MANAGER" folder on shared storage, because
 * SAF requires the user to pick a destination for every new Drive file.
 */
object GoogleDriveBackup {
    /** Folder that holds every backup this app writes. */
    const val FOLDER_NAME = "WALLET MANAGER"

    /** Fixed file name used for Google Drive auto-backup/restore. */
    const val DRIVE_BACKUP_FILE_NAME = "wallet manager.db"

    /** Fixed file name used for local DB backups. */
    const val LOCAL_BACKUP_FILE_NAME = "WALLET MANAGER.DB"

    /** MIME type used for the SAF "save to Drive" picker. */
    const val BACKUP_MIME = "application/octet-stream"

    /** Backup folder, always named WALLET MANAGER (under the chosen base folder when set). */
    fun localBackupDir(path: String? = null): File {
        val base = if (!path.isNullOrBlank()) File(path) else Environment.getExternalStorageDirectory()
        return if (base.name.equals(FOLDER_NAME, ignoreCase = true)) base else File(base, FOLDER_NAME)
    }

    /** Writes the DB backup into the chosen local backup folder, replacing the same-named file. */
    fun backupToLocalFolder(context: Context, path: String? = null): File {
        val dir = localBackupDir(path).apply { mkdirs() }
        val file = File(dir, LOCAL_BACKUP_FILE_NAME)
        file.writeBytes(BackupManager.buildBackupBytes(context))
        return file
    }

    /** True when legacy shared-storage write permission has been granted. */
    fun hasStoragePermission(context: Context): Boolean =
        (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) ||
            (ContextCompat.checkSelfPermission(
                context,
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
            ) == PackageManager.PERMISSION_GRANTED)

    /** True when the app still holds persisted read/write access to a SAF URI. */
    fun hasPersistedUriPermission(context: Context, uri: Uri): Boolean =
        context.contentResolver.persistedUriPermissions.any {
            (it.uri == uri) && it.isReadPermission && it.isWritePermission
        }

    /** Finds or creates a folder named WALLET MANAGER inside the chosen tree URI. */
    private fun walletManagerFolder(context: Context, treeUri: Uri): Uri? = runCatching {
        val resolver = context.contentResolver
        val parentId = DocumentsContract.getTreeDocumentId(treeUri)
        val treeDocUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, parentId)
        val children = DocumentsContract.buildChildDocumentsUriUsingTree(treeUri, parentId)
        resolver.query(
            children,
            arrayOf(
                DocumentsContract.Document.COLUMN_DOCUMENT_ID,
                DocumentsContract.Document.COLUMN_DISPLAY_NAME,
            ),
            null, null, null,
        )?.use { cursor ->
            while (cursor.moveToNext()) {
                if (cursor.getString(1).equals(FOLDER_NAME, ignoreCase = true)) {
                    return@runCatching DocumentsContract.buildDocumentUriUsingTree(treeUri, cursor.getString(0))
                }
            }
        }
        DocumentsContract.createDocument(
            resolver,
            treeDocUri,
            DocumentsContract.Document.MIME_TYPE_DIR,
            FOLDER_NAME,
        )
    }.getOrNull()

    /** Backs up into a WALLET MANAGER folder inside the chosen tree — no file permission needed. */
    fun backupToLocalTree(context: Context, treeUri: Uri, fileName: String = LOCAL_BACKUP_FILE_NAME): Boolean {
        val folder = walletManagerFolder(context, treeUri) ?: return false
        val resolver = context.contentResolver
        val existing = findChildDocument(context, folder, fileName)
        val target = existing ?: DocumentsContract.createDocument(resolver, folder, BACKUP_MIME, fileName) ?: return false
        resolver.openOutputStream(target, "wt")?.use { it.write(BackupManager.buildBackupBytes(context)) } ?: return false
        return true
    }

    /** Converts a chosen tree URI into a filesystem path when it points at local storage. */
    fun treeUriToPath(uri: Uri): String? = runCatching {
        val docId = DocumentsContract.getTreeDocumentId(uri)
        val parts = docId.split(":", limit = 2)
        if (parts.size == 2) {
            val root = if (parts[0] == "primary") "/storage/emulated/0" else "/storage/${parts[0]}"
            if (parts[1].isEmpty()) root else "$root/${parts[1]}"
        } else {
            uri.path?.substringAfter("/tree/", "")
        }
    }.getOrNull()

    /** Human-readable name of a chosen folder URI. */
    fun folderDisplayName(uri: Uri): String = runCatching {
        DocumentsContract.getTreeDocumentId(uri).substringAfter(":", DocumentsContract.getTreeDocumentId(uri))
    }.getOrDefault(uri.lastPathSegment ?: "Selected folder")

    /** Writes the current backup bytes into a URI returned by the SAF document picker. */
    fun writeBackupToUri(context: Context, uri: Uri): Boolean = runCatching {
        val out = context.contentResolver.openOutputStream(uri) ?: return false
        out.use { it.write(BackupManager.buildBackupBytes(context)) }
        true
    }.getOrDefault(defaultValue = false)

    /** Finds a child document by name inside a folder document/tree. */
    private fun findChildDocument(context: Context, folderUri: Uri, name: String): Uri? = runCatching {
        val resolver = context.contentResolver
        val treeId = runCatching { DocumentsContract.getTreeDocumentId(folderUri) }.getOrNull() ?: return@runCatching null
        val docId = runCatching { DocumentsContract.getDocumentId(folderUri) }.getOrDefault(treeId)
        val children = DocumentsContract.buildChildDocumentsUriUsingTree(folderUri, docId)
        resolver.query(
            children,
            arrayOf(
                DocumentsContract.Document.COLUMN_DOCUMENT_ID,
                DocumentsContract.Document.COLUMN_DISPLAY_NAME,
            ),
            null, null, null,
        )?.use { cursor ->
            while (cursor.moveToNext()) {
                if (cursor.getString(1).equals(name, ignoreCase = true)) {
                    val docId = cursor.getString(0)
                    return@runCatching DocumentsContract.buildDocumentUriUsingTree(folderUri, docId)
                }
            }
        }
        null
    }.getOrNull()

    /** Resolves the fixed Drive backup file inside WALLET MANAGER in the chosen Drive tree. */
    fun findDriveBackupFile(context: Context, treeUri: Uri): Uri? {
        val folder = walletManagerFolder(context, treeUri)
        return folder?.let { findChildDocument(context, it, DRIVE_BACKUP_FILE_NAME) }
            ?: findChildDocument(context, treeUri, DRIVE_BACKUP_FILE_NAME)
    }

    /**
     * Writes the backup to the fixed "wallet manager.db" file inside the WALLET MANAGER folder of
     * the chosen Drive tree. Overwrites the existing file when present.
     */
    fun backupToDriveTree(context: Context, treeUri: Uri): Boolean = runCatching {
        val resolver = context.contentResolver
        val direct = findChildDocument(context, treeUri, DRIVE_BACKUP_FILE_NAME)
        val treeLooksLikeWalletFolder = folderDisplayName(treeUri).equals(FOLDER_NAME, ignoreCase = true)
        val folder = when {
            (direct != null) || treeLooksLikeWalletFolder -> treeUri
            else -> walletManagerFolder(context, treeUri) ?: return false
        }
        val existing = direct ?: findChildDocument(context, folder, DRIVE_BACKUP_FILE_NAME)
        val target = existing ?: run {
            val parentDoc = if (folder == treeUri) {
                val treeId = DocumentsContract.getTreeDocumentId(treeUri)
                DocumentsContract.buildDocumentUriUsingTree(treeUri, treeId)
            } else folder
            DocumentsContract.createDocument(resolver, parentDoc, BACKUP_MIME, DRIVE_BACKUP_FILE_NAME)
        } ?: return false
        resolver.openOutputStream(target, "wt")?.use { it.write(BackupManager.buildBackupBytes(context)) }
            ?: return false
        true
    }.getOrDefault(defaultValue = false)

}
