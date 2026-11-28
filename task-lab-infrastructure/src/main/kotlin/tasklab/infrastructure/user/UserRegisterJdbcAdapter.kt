package tasklab.infrastructure.user

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.stereotype.Repository
import tasklab.core.user.domain.NewUser
import tasklab.core.user.domain.RegisterUser
import tasklab.core.user.port.RegisterUserRepositoryPort

@Repository
class UserRegisterJdbcAdapter(
    private val jdbcTemplate: NamedParameterJdbcTemplate,
) : RegisterUserRepositoryPort {
    override fun execute(newUser: NewUser) {
        val sql =
            """"
            INSERT INTO users (name, email, password)
            VALUES (:name, :email, :password)
            """.trimIndent()

        val params = MapSqlParameterSource()
            .addValue("name", newUser.name.value)
            .addValue("email", newUser.email.value)
            .addValue("password", newUser.hashedPassword.value)

        jdbcTemplate.update(sql, params)
        // TODO: クラス名やインターフェイス名を統一する。
    }
}
