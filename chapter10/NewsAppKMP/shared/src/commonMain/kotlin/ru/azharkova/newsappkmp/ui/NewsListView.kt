package ru.azharkova.newsappkmp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.seiko.imageloader.rememberImagePainter
import ru.azharkova.newsappkmp.data.NewsItem
import ru.azharkova.newsappkmp.viewmodels.NewsItemVM
import ru.azharkova.newsappkmp.viewmodels.NewsViewModel

@Composable
fun NewsListItemView(item: NewsItem, modifier: Modifier = Modifier, onFavoriteClick: (NewsItem) -> Unit = {}) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp,8.dp).background(Color.White),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceAround,
    ) {
        Box(Modifier.width(120.dp).height(120.dp).padding(0.dp, 0.dp, 8.dp, 0.dp)) {
            Image(
                painter = rememberImagePainter(item.urlToImage.orEmpty()),
                contentDescription = "image",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            IconButton(onClick = { onFavoriteClick.invoke(item) }) {
                Icon(
                    imageVector = if (item.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "favorite",
                    modifier = Modifier.width(50.dp).height(50.dp),
                )
            }
        }
        Column {
            Text(text = item.title.orEmpty(), style = MaterialTheme.typography.titleMedium)
            Text(text = item.content.orEmpty(), style = MaterialTheme.typography.titleSmall, maxLines = 3)
            Text(text = item.publishedAt.orEmpty(), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun NewsListView(items: List<NewsItem>, onClick: (NewsItem)->Unit, onFavoriteClick: (NewsItem) -> Unit) {
    LazyColumn(
        contentPadding = // 1.
        PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        modifier = Modifier.background(Color.White)
    ) {
        items(items) {
            NewsListItemView(it, onFavoriteClick = onFavoriteClick,  modifier = Modifier.clickable {
                onClick.invoke(it)
            })
        }
    }
}

@Composable
fun NewsListScreen(viewModel: NewsViewModel, onClick: (NewsItem)->Unit) {
    LaunchedEffect(Unit) {
        println("onStart")
        viewModel.loadNews()
    }
    val newsList: List<NewsItem>? by viewModel.newsFlow.collectAsState(emptyList())
    NewsListView(newsList.orEmpty(), onClick, { viewModel.onFavoriteClick(it)})
}

@Composable
fun NewsItemDataView(viewModel: NewsItemVM) {
    val data by viewModel.model.collectAsState(null)
    NewsItemView(
        image = rememberImagePainter(data?.urlToImage.orEmpty()),
        title = data?.title.orEmpty(),
        text = data?.content.orEmpty()
    )
}

@Composable
fun NewsItemView(
    modifier: Modifier = Modifier,
    image: Painter,
    title: String = "",
    text: String = ""
) {
    Column(modifier = modifier.padding(horizontal = 20.dp, vertical = 20.dp)) {
        Image(painter = image,
            contentDescription = "image",
            modifier = Modifier.height(200.dp))
        Text(title,style = TextStyle.Default)
        Text(text)
    }
}