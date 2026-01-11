package ru.azharkova.newsappkmp.data

data class NewsList(
    val totalResults: Int,
    val articles: List<NewsItem>
)