package tasklab.core.user.domainService

import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.Result
import com.github.michaelbull.result.andThen
import com.github.michaelbull.result.mapError
import com.github.michaelbull.result.runCatching
import tasklab.core.user.domain.UserEmail
import tasklab.core.user.port.UserFoundByEmailRepositoryPort

class EmailExistCheckDomainService(
    private val userFoundByEmailRepositoryPort: UserFoundByEmailRepositoryPort
) {

    fun execute(email: UserEmail): Result<Unit, EmailNotExist> {
        return runCatching {
            userFoundByEmailRepositoryPort.execute(email)
        }.mapError {
            EmailNotExist
        }.andThen { exists ->
            if (exists) Ok(Unit) else Err(EmailNotExist)
        }
    }

    object EmailNotExist
}
