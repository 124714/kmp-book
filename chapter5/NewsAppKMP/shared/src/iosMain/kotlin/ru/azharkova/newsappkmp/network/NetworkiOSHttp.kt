package ru.azharkova.newsappkmp.network

import kotlinx.cinterop.BetaInteropApi
import platform.Foundation.NSMutableURLRequest
import platform.Foundation.NSString
import platform.Foundation.NSURL
import platform.Foundation.NSURLSession
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.create
import platform.Foundation.dataTaskWithRequest
import platform.Foundation.setAllHTTPHeaderFields
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

actual class NetworkHttp actual constructor(){

val urlSession: NSURLSession by lazy {
    NSURLSession.sharedSession
}

    @OptIn(BetaInteropApi::class)
    actual suspend inline fun<reified T> request(path: String): Result<T> {
        val url = NSURL.URLWithString(path)
        val headers = NetworkConfiguration.header as Map<Any?, *>
        val urlRequest = NSMutableURLRequest(url!!)
            urlRequest.setAllHTTPHeaderFields(headers)
        print(url)

        return suspendCoroutine { coroutine ->
            urlSession.dataTaskWithRequest(urlRequest) { data, response, error ->

                try {
                    val content = NSString.create(data!!, encoding =  NSUTF8StringEncoding).toString()
                    print(content)
                    coroutine.resume(Result.success(JsonDecoder.instance.decode<T>(content)))
                } catch (e: Exception) {
                    print(e.message)
                    coroutine.resume(Result.failure(e))
                }
            }.resume()
        }
    }
}