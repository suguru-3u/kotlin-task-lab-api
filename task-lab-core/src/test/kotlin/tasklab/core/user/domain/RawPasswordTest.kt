package tasklab.core.task.domain.user

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.FreeSpec
import io.kotest.datatest.withTests
import io.kotest.matchers.shouldBe
import tasklab.core.user.domain.RawPassword

class RawPasswordTest : FreeSpec({

    "正常系" - {
        withTests(
            listOf(
                ValidTitle("パスワードが15文字", "a".repeat(15)),
                ValidTitle("パスワードに絵文字15文字", "😭".repeat(15))
            )
        ) { (_, input) ->
            RawPassword(input).value shouldBe input
        }
    }

    "異常系" - {
        withTests(
            listOf(
                InvalidTitle("パスワードが空", "", "Password must not be empty"),
                InvalidTitle("パスワードが空文字", " ", "Password must not be empty"),
                InvalidTitle("パスワードが空文字で15文字", " ".repeat(15), "Password must not be empty"),
                InvalidTitle("パスワードが14文字", "p".repeat(14), "Password must have at least 15 characters"),
                InvalidTitle("パスワードに絵文字14文字", "😭".repeat(14), "Password must have at least 15 characters"),
            )
        ) { (_, input, message) ->
            shouldThrow<IllegalArgumentException> {
                RawPassword(input)
            }.message shouldBe message
        }
    }
})

private data class ValidTitle(
    val label: String,
    val input: String
)

private data class InvalidTitle(
    val label: String,
    val input: String,
    val message: String
)
