package ru.azharkova.newsappkmp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("news")
data class NewsItemEntity(
    val author: String?,
    val title: String?, val description: String?,
    @PrimaryKey(autoGenerate = false) val url: String,
    val urlToImage: String?,
    val publishedAt: String?,
    val content: String?,
    var isFavorite: Boolean = false
)