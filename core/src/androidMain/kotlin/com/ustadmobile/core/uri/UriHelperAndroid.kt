package com.ustadmobile.core.uri

import android.annotation.SuppressLint
import android.content.Context
import androidx.core.net.toFile
import com.ustadmobile.core.util.ext.getFileNameAndSize
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.io.Source
import kotlinx.io.asSource
import kotlinx.io.buffered
import java.io.IOException

class UriHelperAndroid(private val appContext: Context): UriHelper{

    override suspend fun getMimeType(uri: String): String? {
        return appContext.contentResolver.getType(Uri.parse(uri))
    }

    override suspend fun getFileName(uri: String): String {
        return appContext.contentResolver.getFileNameAndSize(Uri.parse(uri)).first
    }

    override suspend fun getSize(uri: String): Long {
        val parsedUri = Uri.parse(uri)
        return if(parsedUri.scheme == "file") {
            withContext(Dispatchers.IO) { parsedUri.toFile().length() }
        }else {
            appContext.contentResolver.getFileNameAndSize(parsedUri).second
        }
    }

    @SuppressLint("Recycle") //The input stream is closed when the source is closed.
    override suspend fun openSource(uri: String): Source {
        val parsedUri = Uri.parse(uri)
        return appContext.contentResolver.openInputStream(parsedUri)?.asSource()?.buffered()
            ?: throw IOException("Could not open uri: $uri")
    }
}