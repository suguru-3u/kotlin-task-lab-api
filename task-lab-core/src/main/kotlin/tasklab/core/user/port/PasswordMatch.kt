package tasklab.core.user.port

import tasklab.core.user.domain.HashedPassword
import tasklab.core.user.domain.RawPassword

interface PasswordMatch {
    fun execute(rawPassword: RawPassword, encodePassword: HashedPassword): Boolean
}
