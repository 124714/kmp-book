package ru.azharkova.newsappkmp.data

import kotlinx.serialization.SerialName

@kotlinx.serialization.Serializable
data class NewsItem(
    @SerialName("author") val author: String?,
    val title: String?, val description: String?,
    val url: String, val urlToImage: String?,
    val publishedAt: String?,
    val content: String?,
    var isFavorite: Boolean = false
)

fun NewsItemEntity.toItem() = NewsItem(author = author, title = title, description = description, url = url, urlToImage = urlToImage, publishedAt = publishedAt, content = content, isFavorite = isFavorite)

fun NewsItem.toEntity() = NewsItemEntity(author = author, title = title, description = description, url = url, urlToImage = urlToImage, publishedAt = publishedAt, content = content,  isFavorite = isFavorite)