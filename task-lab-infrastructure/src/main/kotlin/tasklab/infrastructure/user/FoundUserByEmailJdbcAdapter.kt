package tasklab.infrastructure.user

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import tasklab.core.user.domain.User
import tasklab.core.user.domain.UserEmail
import tasklab.core.user.domain.UserName
import tasklab.core.user.port.FoundUserByEmailRepositoryPort

class FoundUserByEmailJdbcAdapter(
    private val jdbcTemplate: NamedParameterJdbcTemplate
) : FoundUserByEmailRepositoryPort {
    override fun execute(email: UserEmail): User {
        val sql =
            """
                SELECT id, name, email, password
                FROM users
                WHERE email = :email
            """.trimIndent()

        val params =
            MapSqlParameterSource()
                .addValue("email", email.value)

        return jdbcTemplate.queryForObject(sql, params) { rs, _ ->
            User.fromRepository(
                id = rs.getLong("id"),
                name = rs.getString("name"),
                email = rs.getString("email"),
                password = rs.getString("password")
            )
        }
    }
}
