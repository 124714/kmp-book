package ru.azharkova.newsappkmp.network;

expect class NetworkHttp constructor() {
    suspend inline fun<reified T> request(path: String): Result<T>
}