package ru.azharkova.newsappkmp.storage

import ru.azharkova.newsappkmp.data.AppDatabase
import ru.azharkova.newsappkmp.data.NewsItemEntity
import ru.azharkova.newsappkmp.data.NewsListDao

class NewsRepository constructor(
    private val database: AppDatabase
) {

    private val dao: NewsListDao by lazy {
        database.getDao()
    }

    suspend fun getAll(): List<NewsItemEntity> {
        return dao.getAll()
    }

    suspend fun save(item: NewsItemEntity) {
        val all = getAll()
        if (all.find { it.url == item.url } == null) {
            dao.insert(item)
        } else {
            dao.updateItem(item)
        }
    }

    suspend fun saveAll(items: List<NewsItemEntity>) {
        items.forEach { save(it) }
    }

    suspend fun update(item: NewsItemEntity) {
        dao.updateItem(item)
    }
}
