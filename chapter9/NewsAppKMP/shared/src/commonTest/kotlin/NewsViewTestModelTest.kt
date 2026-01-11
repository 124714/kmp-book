import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.mock
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import ru.azharkova.newsappkmp.usecases.NewsUseTestCase

class NewsViewTestModelTest : FunSpec({

    val useCase = mock<NewsUseTestCase> {
        everySuspend {
            execute(Unit)
        } returns testNewsJson
        everySuspend {
            invoke(Unit)
        } returns Result.success(testNewsJson)
    }

    test("check loadNews") {
        val result = useCase.invoke(Unit)
        result shouldBe Result.success(testNewsJson)
    }
})
