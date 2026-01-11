package ru.azharkova.newsappkmp.data

data class NewsItemsList(
    val totalResults: Int,
    val articles: List<NewsItem>
)