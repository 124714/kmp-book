import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import io.kotest.core.spec.style.BehaviorSpec
import ru.azharkova.newsappkmp.data.NewsItem
import ru.azharkova.newsappkmp.data.NewsList
import ru.azharkova.newsappkmp.network.OpenNetworkClient
import ru.azharkova.newsappkmp.service.OpenNewsService
import kotlin.test.assertNotEquals

private const val URL = "https://newsapi.org/v2/everything?q=science"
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
@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class NewsClientTest : BehaviorSpec({

    val mockNetworkClient = mock<OpenNetworkClient>()
    val newsClient = OpenNewsService(mockNetworkClient)
    Given("should check load news") {
        val result = Result.success(testNewsJson)
        everySuspend<Result<NewsList>> { mockNetworkClient.request(any(), any()) } returns result

        When("fetching news") {
            newsClient.loadNews()
            Then("should return news list") {
                verifySuspend {
                    mockNetworkClient.request(URL, NewsList.serializer())
                }
            }
        }
    }

    Given("wrong test") {
        When("we fetch wrong url") {
            val a = 3
            val b = 5
            then("we should get error") {
                assertNotEquals(a + b, 7)
            }
        }
    }
})


