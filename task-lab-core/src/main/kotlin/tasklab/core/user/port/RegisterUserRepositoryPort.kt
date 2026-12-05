package tasklab.core.user.port

import tasklab.core.user.domain.NewUser

interface RegisterUserRepositoryPort {

    fun execute(newUser: NewUser)
}
