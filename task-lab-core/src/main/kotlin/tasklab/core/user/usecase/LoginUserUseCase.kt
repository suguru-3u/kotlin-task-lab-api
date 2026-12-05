package tasklab.core.user.usecase

import com.github.michaelbull.result.Result
import tasklab.core.user.domain.RawPassword
import tasklab.core.user.domain.UserEmail
import tasklab.core.user.usecase.LoginUserInteractor.LoginFailure

interface LoginUserUseCase {

    fun execute(input: Input): Result<Unit, LoginFailure>

    class Input(
        val email: UserEmail,
        val password: RawPassword
    )
}
