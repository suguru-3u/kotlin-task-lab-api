package tasklab.core.user.domain

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.FreeSpec
import io.kotest.datatest.withTests
import io.kotest.matchers.shouldBe
import tasklab.core.util.InvalidCase
import tasklab.core.util.ValidCase

class RawPasswordTest : FreeSpec({

    "正常系" - {
        withTests(
            listOf(
                ValidCase("パスワードが15文字", "a".repeat(15)),
                ValidCase("パスワードに絵文字15文字", "😭".repeat(15))
            )
        ) { (_, input) ->
            RawPassword(input).value shouldBe input
        }
    }

    "異常系" - {
        withTests(
            listOf(
                InvalidCase("パスワードが空", "", "Password must not be empty"),
                InvalidCase("パスワードが空文字", " ", "Password must not be empty"),
                InvalidCase("パスワードが空文字で15文字", " ".repeat(15), "Password must not be empty"),
                InvalidCase("パスワードが14文字", "p".repeat(14), "Password must have at least 15 characters"),
                InvalidCase("パスワードに絵文字14文字", "😭".repeat(14), "Password must have at least 15 characters"),
            )
        ) { (_, input, message) ->
            shouldThrow<IllegalArgumentException> {
                RawPassword(input)
            }.message shouldBe message
        }
    }
})
