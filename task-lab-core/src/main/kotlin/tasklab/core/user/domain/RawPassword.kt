package tasklab.core.user.domain

/**
 * NIST（米国国立標準技術研究所）のガイドラインの推奨事項に基づき、
 * ドメインルールを決めている。(2026年12月時点)
 * 今後世界のトレンドが変わった際にも対応できるようにする必要があるので定期的に見直すこと
 */

@JvmInline
value class RawPassword(
    val value: String
) {
    init {
        val minLength = 15
        require(value.isNotEmpty()) { "Password must not be empty" }
        require(value.length < minLength) { "Password must have at least $minLength characters" }
    }
}
