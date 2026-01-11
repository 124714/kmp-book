package ru.azharkova.newsappkmp.data

import kotlinx.serialization.Serializable

@Serializable
data class NewsList(
    val totalResults: Int,
    val articles: List<NewsItem>
)