package tasklab.infrastructure.user

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import tasklab.core.task.domain.TaskId
import tasklab.core.user.domain.RegisterUser
import tasklab.core.user.domain.UserEmail
import tasklab.core.user.port.UserFoundByEmailRepositoryPort

class UserFoundByEmailJdbcAdapter(
    private val jdbcTemplate: NamedParameterJdbcTemplate
) : UserFoundByEmailRepositoryPort {

    override fun execute(email: UserEmail): RegisterUser {
        val sql =
            """
            SELECT id, email, password FROM users WHERE email = :email
            """.trimIndent()

        val params =
            MapSqlParameterSource().addValue("email", email.value)

        return jdbcTemplate.queryForObject(sql, params) { rs, _ ->
            // TODO:やっぱりユーザークラスを作成すべきかも
            RegisterUser(
            )
        }
    }
}
