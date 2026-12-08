package tasklab.core.user.domain

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.FreeSpec
import io.kotest.datatest.withTests
import io.kotest.matchers.shouldBe
import tasklab.core.util.InvalidCase
import tasklab.core.util.ValidCase

class UserNameTest : FreeSpec({

    "正常系" - {
        withTests(
            listOf(
                ValidCase("ユーザー名が1文字", "a"),
                ValidCase("ユーザー名が100文字", "a".repeat(100)),
                ValidCase("ユーザー名に絵文字100文字", "😭".repeat(100))
            )
        ) { (_, input) ->
            UserName.of(input).value shouldBe input
        }
    }

    "異常系" - {
        withTests(
            listOf(
                InvalidCase(
                    label = "ユーザー名が空文字",
                    input = "",
                    message = "User name must not be empty"
                ),
                InvalidCase(
                    label = "ユーザー名が空白",
                    input = " ",
                    message = "User name must not be empty"
                ),
                InvalidCase(
                    label = "ユーザー名が101文字",
                    input = "a".repeat(101),
                    message = "User name must not exceed 100"
                ),
                InvalidCase(
                    label = "ユーザー名が絵文字で101文字",
                    input = "😭".repeat(101),
                    message = "User name must not exceed 100"
                ),
            )
        ) { (_, input, message) ->
            shouldThrow<IllegalArgumentException> {
                UserName.of(input)
            }.message shouldBe message
        }
    }
})
