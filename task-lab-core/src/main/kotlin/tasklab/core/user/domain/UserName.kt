package tasklab.core.user.domain


/**
 * TODO:　将来的に性と名を分けることを検討する
 */

@JvmInline
value class UserName private constructor(
    val value: String
) {
    companion object {
        val MAX_LENGTH = 100

        fun of(value: String): UserName {
            val trimmedValue = value.trim()
            require(trimmedValue.isNotEmpty()) { "User name must not be empty" }
            require(
                trimmedValue.codePointCount(
                    0,
                    trimmedValue.length
                ) <= MAX_LENGTH
            ) { "User name must not exceed 100" }
            return UserName(value)
        }
    }
}
