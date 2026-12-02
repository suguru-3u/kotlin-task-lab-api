package tasklab.infrastructure.user

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Repository
import tasklab.core.user.domain.HashedPassword
import tasklab.core.user.domain.RawPassword
import tasklab.core.user.port.PasswordMatch

@Repository
class PasswordMatchAdapter(
    private val passwordEncoder: PasswordEncoder
) : PasswordMatch {
    override fun execute(rawPassword: RawPassword, encodePassword: HashedPassword): Boolean {
        return passwordEncoder.matches(rawPassword.value, encodePassword.value)
    }
}
