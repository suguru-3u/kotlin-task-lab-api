package tasklab.core.user.domain

/**
 * メールアドレスのドメインルール。(2026年12月時点)
 *
 * - 長さ: RFC 5321 に基づき、全体 254 文字以下・ローカル部 64 文字以下
 *   (全体の上限は RFC 3696 Errata 1690 による。SMTP の path 256 から "<" ">" を除いた値)
 * - 形式: WHATWG HTML Standard の input type=email の定義をベースにする
 *   - ASCII のみ許可（国際化メールアドレス RFC 6531 は対象外）
 *   - ドメインには "." を 1 つ以上必須とし、"user@localhost" のようなアドレスは弾く
 *   - ドメインラベルは 63 文字以内で、先頭・末尾にハイフンを置けない
 *   - ローカル部の "." は位置・連続を制限しない。
 *     docomo / au の旧形式アドレス（"taro..x@docomo.ne.jp" や "taro.@ezweb.ne.jp"）は
 *     RFC 違反だが実在するため許可する
 * - 正規化: 前後の空白を除去し、全体を小文字にする。
 *   「大文字小文字を区別しない」ルールを DB の照合順序に任せず、ドメインで明示するため。
 *   Gmail の "." 除去や "+tag" 除去はプロバイダ固有の仕様なので行わない
 *
 * 正規化は init では行えない（value を書き換えられない）ため、
 * コンストラクタを private にし、companion object の invoke 経由で生成する。
 */
@JvmInline
value class UserEmail private constructor(
    val value: String
) {
    companion object {
        private const val MAX_LENGTH = 254
        private const val LOCAL_PART_MAX_LENGTH = 64

        private val FORMAT =
            Regex(
                "^[a-z0-9.!#$%&'*+/=?^_`{|}~-]+" +
                    "@[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?" +
                    "(?:\\.[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?)+$"
            )

        operator fun invoke(raw: String): UserEmail {
            val normalized = raw.trim().lowercase()

            require(normalized.isNotEmpty()) { "User email must not be empty" }
            require(normalized.length <= MAX_LENGTH) {
                "User email must not exceed $MAX_LENGTH characters"
            }
            require(normalized.count { it == '@' } == 1) { "User email must contain exactly one @" }
            require(normalized.substringBefore('@').length <= LOCAL_PART_MAX_LENGTH) {
                "User email local part must not exceed $LOCAL_PART_MAX_LENGTH characters"
            }
            require(FORMAT.matches(normalized)) { "User email format is invalid" }

            return UserEmail(normalized)
        }
    }
}
