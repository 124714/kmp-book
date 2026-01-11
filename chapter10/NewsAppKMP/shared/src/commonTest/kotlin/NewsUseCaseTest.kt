import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.mock
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import ru.azharkova.newsappkmp.service.OpenNewsService
import ru.azharkova.newsappkmp.usecases.NewsUseTestCase

class NewsUseCaseTest : FunSpec({
    val newsService = mock<OpenNewsService> {
        everySuspend { loadNews() } returns Result.success(testNewsJson)
    }
    val newsUseCase = NewsUseTestCase(newsService)

    test("NewsUseCase execute") {
        val result = newsUseCase.execute(Unit)
        result shouldBe testNewsJson
    }
})
