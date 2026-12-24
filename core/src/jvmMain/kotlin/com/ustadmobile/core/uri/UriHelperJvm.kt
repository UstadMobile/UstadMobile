package com.ustadmobile.core.uri

import com.ustadmobile.core.io.await
import com.ustadmobile.libcache.headers.FileMimeTypeHelperImpl
import io.ktor.client.HttpClient
import io.ktor.client.request.head
import io.ktor.client.statement.discardRemaining
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.io.Source
import kotlinx.io.asSource
import kotlinx.io.buffered
import kotlinx.io.files.FileSystem
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import okhttp3.OkHttpClient
import java.net.URI
import kotlin.io.path.toPath
import okhttp3.Request as OkHttpRequest

class UriHelperJvm(
    private val mimeTypeHelperImpl: FileMimeTypeHelperImpl,
    private val httpClient: HttpClient,
    private val okHttpClient: OkHttpClient,
    private val fileSystem: FileSystem = SystemFileSystem,
): UriHelper {

    override suspend fun getMimeType(uri: String): String? {
        val uriLowercase = uri.lowercase()

        //In future: can use cache
        return if(uriLowercase.startsWith("http://") || uriLowercase.startsWith("https://")) {
            val response = httpClient.head(uri)
            response.headers["content-type"].also {
                response.discardRemaining()
            }
        }else {
             mimeTypeHelperImpl.mimeTypeByUri(uri)
        }
    }


    @Suppress("NewApi") //This is JVM only
    override suspend fun getSize(uri: String): Long {
        val uriLowercase = uri.lowercase()

        return if(uriLowercase.startsWith("http://") || uriLowercase.startsWith("https://")) {
            val response = httpClient.head(uri)
            response.headers["content-length"].also {
                response.discardRemaining()
            }?.toLongOrNull() ?: -1
        }else {
            withContext(Dispatchers.IO) {
                URI(uri).toPath().toFile().length()
            }
        }
    }

    override suspend fun getFileName(uri: String): String {
        return uri.substringAfterLast("/").substringBefore("?")
    }


    override suspend fun openSource(uri: String): Source {
        val uriLowercase = uri.lowercase()
        return if(uriLowercase.startsWith("file:")) {
            fileSystem.source(Path(URI(uri).path)).buffered()
        }else {
            //OkHttp will be cached
            val okRequest = OkHttpRequest.Builder()
                .url(uri)
                .build()
            val call = okHttpClient.newCall(okRequest)

            val response = call.await()
            return withContext(Dispatchers.IO) {
                response.body?.byteStream()?.asSource()?.buffered()
            } ?: throw IllegalStateException("response as no body")
        }
    }
}
