package tasklab.core.user.usecase

import com.github.michaelbull.result.Result
import tasklab.core.user.domain.RegisterUser

interface RegisterUserUseCase {

    fun execute(input: Input): Result<Unit, Unit>

    class Input(
        val registerUser: RegisterUser
    )
}
