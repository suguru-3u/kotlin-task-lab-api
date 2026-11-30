package tasklab.core.user.usecase

import com.github.michaelbull.result.Result
import tasklab.core.user.domain.RawPassword
import tasklab.core.user.domain.UserEmail

interface LoginUserUseCase {

    fun execute(input: Input): Result<Unit, Unit>

    class Input(
        val email: UserEmail,
        val password: RawPassword
    )
}
