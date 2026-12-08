package tasklab.core.user.port

import tasklab.core.user.domain.User
import tasklab.core.user.domain.UserEmail

interface FoundUserByEmailRepositoryPort {
    fun execute(email: UserEmail): User
}
