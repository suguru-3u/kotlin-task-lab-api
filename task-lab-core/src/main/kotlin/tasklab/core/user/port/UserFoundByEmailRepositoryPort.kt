package tasklab.core.user.port

import tasklab.core.user.domain.RegisterUser
import tasklab.core.user.domain.UserEmail

interface UserFoundByEmailRepositoryPort {
    // TODO: 戻り値はUserクラスにする必要がありそう
    fun execute(email: UserEmail): RegisterUser
}
