package com.thesoftmax.aiclicker.core.common.backup.internal.file

import android.content.ContentResolver
import android.database.MatrixCursor
import android.net.Uri
import android.os.Build
import android.provider.DocumentsContract
import android.provider.OpenableColumns

import androidx.test.ext.junit.runners.AndroidJUnit4

import com.thesoftmax.aiclicker.core.common.backup.model.BackupFileInfo

import io.mockk.every
import io.mockk.mockk

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** Test the [BackupFileInfoReader] class. */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class BackupFileInfoReaderTests {

    private companion object {
        private const val EXTERNAL_STORAGE = "com.android.externalstorage.documents"
        private const val DOWNLOADS = "com.android.providers.downloads.documents"
    }

    private val contentResolver: ContentResolver = mockk()
    private val reader = BackupFileInfoReader(contentResolver)

    @Test
    fun read_allValues() {
        val uri = documentUri(EXTERNAL_STORAGE, "primary:Documents/AI Clicker/backup.zip")
        mockQuery(uri, OpenableColumns.DISPLAY_NAME to "ai_clicker_backup.zip", OpenableColumns.SIZE to 2048L)
        mockQuery(uri, DocumentsContract.Document.COLUMN_LAST_MODIFIED to 1234L)

        assertEquals(
            BackupFileInfo(uri, "ai_clicker_backup.zip", 2048L, 1234L, "Documents/AI Clicker"),
            reader.read(uri),
        )
    }

    @Test
    fun read_createdAt_hasPriorityOverLastModified() {
        val uri = documentUri(EXTERNAL_STORAGE, "primary:backup.zip")
        mockQuery(uri, OpenableColumns.DISPLAY_NAME to "backup.zip", OpenableColumns.SIZE to 2048L)
        mockQuery(uri, DocumentsContract.Document.COLUMN_LAST_MODIFIED to 1234L)

        assertEquals(42L, reader.read(uri, createdAtMs = 42L).createdAtMs)
    }

    @Test
    fun read_queryFailure_nameFromUri() {
        val uri = Uri.parse("content://provider/files/backup.zip")
        every { contentResolver.query(any(), any(), any(), any(), any()) } throws SecurityException()

        assertEquals(BackupFileInfo(uri, "backup.zip", null, null, null), reader.read(uri))
    }

    @Test
    fun read_missingColumns() {
        val uri = Uri.parse("content://provider/files/backup.zip")
        every { contentResolver.query(any(), any(), any(), any(), any()) } answers { MatrixCursor(arrayOf("other")).apply { addRow(arrayOf("value")) } }

        assertEquals(BackupFileInfo(uri, "backup.zip", null, null, null), reader.read(uri))
    }

    @Test
    fun location_externalStorage() {
        assertEquals("Documents/AI Clicker", documentLocation(documentUri(EXTERNAL_STORAGE, "primary:Documents/AI Clicker/b.zip")))
    }

    @Test
    fun location_externalStorage_sdCard() {
        assertEquals("Backups", documentLocation(documentUri(EXTERNAL_STORAGE, "1234-5678:Backups/b.zip")))
    }

    @Test
    fun location_externalStorage_volumeRoot() {
        assertEquals("", documentLocation(documentUri(EXTERNAL_STORAGE, "primary:b.zip")))
    }

    @Test
    fun location_downloads_rawPath() {
        assertEquals("Download", documentLocation(documentUri(DOWNLOADS, "raw:/storage/emulated/0/Download/b.zip")))
    }

    @Test
    fun location_downloads_opaqueId() {
        assertNull(documentLocation(documentUri(DOWNLOADS, "msf:1234")))
    }

    @Test
    fun location_otherProvider() {
        assertNull(documentLocation(documentUri("com.google.android.apps.docs.storage", "acc=1;doc=encoded=abc")))
    }

    @Test
    fun location_notADocumentUri() {
        assertNull(documentLocation(Uri.parse("content://provider/files/backup.zip")))
    }

    private fun documentUri(authority: String, documentId: String): Uri =
        DocumentsContract.buildDocumentUri(authority, documentId)

    private fun mockQuery(uri: Uri, vararg columns: Pair<String, Any>) {
        every { contentResolver.query(uri, columns.map { it.first }.toTypedArray(), any(), any(), any()) } answers {
            MatrixCursor(columns.map { it.first }.toTypedArray()).apply { addRow(columns.map { it.second }.toTypedArray()) }
        }
    }
}
