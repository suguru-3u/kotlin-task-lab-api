package tasklab.core.user.usecase

import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.onErr
import com.github.michaelbull.result.Result
import jakarta.inject.Named
import tasklab.core.user.domain.NewUser
import tasklab.core.user.domainService.EmailDuplicationCheckDomainService
import tasklab.core.user.port.PasswordHasher
import tasklab.core.user.port.RegisterUserRepositoryPort

@Named
class RegisterUserInteractor(
    private val emailDuplicationCheckDomainService: EmailDuplicationCheckDomainService,
    private val passwordHasher: PasswordHasher,
    private val registerUserRepositoryPort: RegisterUserRepositoryPort
) : RegisterUserUseCase {
    override fun execute(input: RegisterUserUseCase.Input): Result<Unit, Unit> {
        emailDuplicationCheckDomainService.execute(input.registerUser.email).onErr {
            return Err(Unit)
        }

        val hashedPassword = passwordHasher.execute(input.registerUser.password)

        registerUserRepositoryPort.execute(
            newUser = NewUser(
                name = input.registerUser.name,
                email = input.registerUser.email,
                hashedPassword = hashedPassword
            )
        )
        return Ok(Unit)
    }
}
