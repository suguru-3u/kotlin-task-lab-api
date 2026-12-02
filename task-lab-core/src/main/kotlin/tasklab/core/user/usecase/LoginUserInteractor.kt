package tasklab.core.user.usecase

import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.Result
import com.github.michaelbull.result.andThen
import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.runCatching
import tasklab.core.user.domainService.EmailExistCheckDomainService
import tasklab.core.user.port.FoundUserByEmailRepositoryPort
import tasklab.core.user.port.PasswordMatch

class LoginUserInteractor(
    private val emailExistCheckDomainService: EmailExistCheckDomainService,
    private val foundUserByEmailRepositoryPort: FoundUserByEmailRepositoryPort,
    private val passwordMatch: PasswordMatch
) : LoginUserUseCase {

    override fun execute(input: LoginUserUseCase.Input): Result<Unit, LoginFailure> {
        return runCatching {
            foundUserByEmailRepositoryPort.execute(input.email)
        }.mapError {
            LoginFailure
        }.andThen {
            if (passwordMatch.execute(rawPassword = input.password, encodePassword = it.password)) {
                Ok(Unit)
            } else {
                Err(LoginFailure)
            }
        }
    }

    object LoginFailure
}
