package tasklab.core.user.port

import tasklab.core.user.domain.UserEmail

interface UserFoundByEmailRepositoryPort {
    fun execute(email: UserEmail): Boolean
}
