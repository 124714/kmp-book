package ru.azharkova.newsappkmp.android

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberImagePainter
import ru.azharkova.newsappkmp.data.NewsItem
import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.viewmodels.NewsViewModel

@Composable
fun NewsListScreen(viewModel: NewsViewModel) {
    LaunchedEffect(Unit) {
        // Загрузка новостей
        viewModel.loadNews()
    }
    val newsList: NewsList? by viewModel.newsFlow.collectAsState()

    // Передача данных в Composable списка
    NewsListView(newsList?.articles.orEmpty())
}

@Composable
fun NewsListView(items: List<NewsItem>) {
    LazyColumn(
        contentPadding = // 1.
        PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    ) {
        items(items) {
// Composable элемента списка
            NewsListItemView(it)
        }
    }
}


@Composable
fun NewsListItemView(item: NewsItem, modifier: Modifier = Modifier) {
// Горизонтальный контейнер
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp,8.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceAround,
    ) {
// Изображение с загрузкой по url
        Image(painter = rememberImagePainter(item.urlToImage.orEmpty()),
            contentDescription = "image",
            modifier = Modifier.width(120.dp).height(120.dp).padding(0.dp, 0.dp, 8.dp, 0.dp))
// Вертикальный контейнер
        Column {
// Текст с настройками стиля
            Text(text = item.title, style = MaterialTheme.typography.titleMedium)
            Text(text = item.content, style = MaterialTheme.typography.titleSmall, maxLines = 3)
            Text(text = item.publishedAt.orEmpty(), style = MaterialTheme.typography.bodyMedium)
        }
    }
}


