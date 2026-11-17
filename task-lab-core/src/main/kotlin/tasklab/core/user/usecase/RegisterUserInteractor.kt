package tasklab.core.user.usecase

import com.github.michaelbull.result.Err
import com.github.michaelbull.result.onErr
import com.github.michaelbull.result.Result
import tasklab.core.user.domainService.UserFoundByEmailDomainService
import tasklab.core.user.port.PasswordHasher

class RegisterUserInteractor(
    private val userFoundByEmailDomainService: UserFoundByEmailDomainService,
    private val passwordHasher: PasswordHasher,
) : RegisterUserUseCase {
    override fun execute(input: RegisterUserUseCase.Input): Result<Unit, Unit> {
        userFoundByEmailDomainService.execute(input.registerUser.email).onErr {
            return Err(Unit)
        }

        val hashedPassword = passwordHasher.execute(input.registerUser.password)

        // ユーザーを登録する
        TODO("Not yet implemented")
    }
}
