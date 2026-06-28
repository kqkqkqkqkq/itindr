@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.util

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

fun Uri.copyUriToTempFile(context: Context): File? {
    return try {
        val contentResolver = context.contentResolver

        val extension = contentResolver.getType(this)?.substringAfterLast("/") ?: "jpg"

        val tempFile = File.createTempFile("upload_", ".$extension", context.cacheDir)

        contentResolver.openInputStream(this)?.use { inputStream ->
            tempFile.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }
        tempFile
    } catch (_: Exception) {
        null
    }
}

fun Context.createTempImageUri(extension: String = "jpg"): Uri? {
    return try {
        val tempFile = File.createTempFile("upload_", ".$extension", this.cacheDir)

        FileProvider.getUriForFile(
            this,
            "${this.packageName}.fileprovider",
            tempFile
        )
    } catch (_: Exception) {
        null
    }
}
