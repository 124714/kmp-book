package ru.azharkova.newsappkmp.network

import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.util.InternalAPI
import kotlinx.serialization.DeserializationStrategy

open class OpenNetworkClient () {
    open val httpClient = createHttpClient()

    @OptIn(InternalAPI::class)
    open suspend fun<T:Any> request(path: String, deserializationStrategy: DeserializationStrategy<T>): Result<T> {
        return try {
            val data = httpClient.get(path)
            print(data)
            val test = data.bodyAsText()
            val result = JsonDecoder.instance.decodeString(deserializationStrategy,test) as T
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}