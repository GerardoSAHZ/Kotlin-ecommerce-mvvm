package com.gerardo.ecommerceappmvvm.presentation.util

import android.content.Context
import android.content.ContextWrapper
import android.graphics.Bitmap
import android.net.Uri
import android.util.Log
import androidx.core.content.FileProvider
import com.gerardo.ecommerceappmvvm.R
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import java.util.*
import org.apache.commons.io.FileUtils

class ComposeFileProvider : FileProvider(R.xml.file_paths) {
    companion object {
        private const val TAG = "ComposeFileProvider"
        private const val JPEG_QUALITY = 100

        @Suppress("TooGenericExceptionCaught")
        fun createFileFromUri(context: Context, uri: Uri): File? {
            return try {
                val stream = context.contentResolver.openInputStream(uri)
                val file =
                    File.createTempFile(
                        "${System.currentTimeMillis()}",
                        ".png",
                        context.cacheDir
                    )
                FileUtils.copyInputStreamToFile(stream, file)
                file
            } catch (e: Exception) {
                Log.e(TAG, "Error creating file from uri", e)
                null
            }
        }

        fun getImageUri(context: Context): Uri {
            val directory = File(context.cacheDir, "images")
            directory.mkdirs()
            val file =
                File.createTempFile(
                    "selected_image_",
                    ".jpg",
                    directory
                )
            val authority = context.packageName + ".fileprovider"
            return getUriForFile(
                context,
                authority,
                file
            )
        }

        fun getPathFromBitmap(context: Context, bitmap: Bitmap): String {
            val wrapper = ContextWrapper(context)
            var file = wrapper.getDir("Images", Context.MODE_PRIVATE)
            file = File(file, "${UUID.randomUUID()}.jpg")
            val stream: OutputStream = FileOutputStream(file)
            bitmap.compress(Bitmap.CompressFormat.JPEG, JPEG_QUALITY, stream)
            stream.flush()
            stream.close()
            return file.path
        }
    }
}
