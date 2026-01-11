import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import ru.azharkova.newsappkmp.data.NewsItem
import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.network.OpenNetworkClient
import ru.azharkova.newsappkmp.service.OpenNewsService
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test

@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class NewsServiceTest {
    private val URL = "https://newsapi.org/v2/everything?q=science"

    val testNewsJson = NewsList(
        totalResults = 1,
        articles = listOf(
            NewsItem(
                author = "las vegas review-journal",
                title = "TESLAS TORCHED IN VEGAS...",
                description = "Police are investigating after an individual is believed to have set several vehicles on fire at a Tesla service center in Las Vegas.",
                url = "https://www.reviewjournal.com/post/3322726",
                urlToImage = "https://www.reviewjournal.com/wp-content/uploads/2025/03/20271272_web1_Teslafire_c2420f.jpg",
                publishedAt = "2025-03-18T18:00:03Z",
                content = "A suspect police who said set multiple Teslas on fire, used Molotov cocktails and shot three rounds into the vehicles at a Tesla Collision Center early Tuesday morning is still on the loose, accordin… [+1891 chars]"
            )
        )
    )

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var newsService: OpenNewsService
    private lateinit var networkClient: OpenNetworkClient

    @BeforeTest
    fun setup() {
        // 1 Инициализируем инстансы
        networkClient = mock<OpenNetworkClient>() // Используем мок зависимостей для тестов
        newsService = OpenNewsService(networkClient)

        // 2 Создаем тестовый диспетчер
        Dispatchers.setMain(testDispatcher) // Set test dispatcher as main
    }

    @AfterTest
    fun tearDown() {
        // Отключаем диспетчер после завершения теста
        Dispatchers.resetMain() // Reset main dispatcher
    }

    @Test
    fun `fetch news successfully`() = runTest {
        // 3 Ответ на метод loadNews
        val result = Result.success(testNewsJson)
        // 4 Создаем мок запрос для сетевого клиента. При любых входных отдаем наш result
        everySuspend<Result<NewsList>> { networkClient.request(any(), any()) } returns result
        val news = newsService.loadNews()
       // assertEquals(news, result)
        // 5 Вызываем метод который нужно протестировать
        newsService.loadNews()
        verifySuspend {
            networkClient.request(URL, NewsList.serializer())
        }
    }
}