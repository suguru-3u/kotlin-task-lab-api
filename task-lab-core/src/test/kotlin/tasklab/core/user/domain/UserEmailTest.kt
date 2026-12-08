package tasklab.core.user.domain

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.FreeSpec
import io.kotest.datatest.withTests
import io.kotest.matchers.shouldBe

class UserEmailTest : FreeSpec({

    "正常系" - {
        withTests(
            listOf(
                ValidTitle(
                    label = "全体で254文字のメールアドレス",
                    input = "a".repeat(64) + "@" + "a".repeat(63) + "." + "a".repeat(63) + "." + "a".repeat(57) + ".com",
                ),
                ValidTitle(
                    label = "64文字のローカルパート",
                    input = "a".repeat(64) + "@example.com",
                )
            )
        ) { (_, input) ->
            val userEmail = UserEmail.invoke(input)
            userEmail.value shouldBe input
        }
    }

    "異常系" - {
        withTests(
            listOf(
                InvalidTitle(
                    label = "空文字",
                    input = "",
                    message = "User email must not be empty"
                ),
                InvalidTitle(
                    label = "空白文字",
                    input = " ",
                    message = "User email must not be empty"
                ),
                InvalidTitle(
                    label = "全体で255文字のメールアドレス",
                    input = "a".repeat(64) + "@" + "a".repeat(179) + "example.com",
                    message = "User email must not exceed 254 characters"
                ),
                InvalidTitle(
                    label = "@が二つ異常含まれるメールアドレス",
                    input = "a".repeat(64) + "@example@example.com",
                    message = "User email must contain exactly one @"
                ),
                InvalidTitle(
                    label = "65文字のローカルパート",
                    input = "a".repeat(65) + "@example.com",
                    message = "User email local part must not exceed 64 characters"
                ),
                InvalidTitle(
                    label = "不正な形式",
                    input = "invalid-email@localhost",
                    message = "User email format is invalid"
                )
            )
        ) { (_, input, message) ->
            shouldThrow<IllegalArgumentException> {
                UserEmail.invoke(input)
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
