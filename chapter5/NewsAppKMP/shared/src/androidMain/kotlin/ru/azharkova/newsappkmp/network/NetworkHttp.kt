package ru.azharkova.newsappkmp.network

import okhttp3.OkHttpClient
import okhttp3.Request
import java.lang.Exception

actual class NetworkHttp {
    val client: OkHttpClient by lazy {
        OkHttpClient()
    }

    actual suspend inline fun<reified T> request(path: String): Result<T> {
        val requestBuilder = Request.Builder()
            .url(path)
        for (header in NetworkConfiguration.header) {
            requestBuilder.addHeader(header.key, header.value)
        }
        requestBuilder.method("GET",null)

        val request = requestBuilder.build()
        try {
            val response = client.newCall(request).await()
            val content = JsonDecoder.instance.decode<T>(response.body!!.string())
            return Result.success(content)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}