package tasklab.infrastructure.user

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.stereotype.Repository
import tasklab.core.task.domain.TaskId
import tasklab.core.user.domain.RegisterUser
import tasklab.core.user.domain.UserEmail
import tasklab.core.user.port.UserFoundByEmailRepositoryPort

@Repository
class UserFoundByEmailJdbcAdapter(
    private val jdbcTemplate: NamedParameterJdbcTemplate
) : UserFoundByEmailRepositoryPort {

    override fun execute(email: UserEmail): Boolean {
        val sql =
            """
            SELECT EXISTS (SELECT 1 FROM users WHERE email = :email)
            """.trimIndent()

        val params =
            MapSqlParameterSource().addValue("email", email.value)

        val result = jdbcTemplate.queryForObject(sql, params, Boolean::class.java)

        return result == true
    }
}
