package tasklab.core.user.domainService

import com.github.michaelbull.result.Result
import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.andThen
import com.github.michaelbull.result.mapError

import com.github.michaelbull.result.orElse
import com.github.michaelbull.result.runCatching
import jakarta.inject.Named
import tasklab.core.user.domain.UserEmail
import tasklab.core.user.port.UserFoundByEmailRepositoryPort

@Named
class EmailDuplicationCheckDomainService(
    private val userFoundByEmailRepositoryPort: UserFoundByEmailRepositoryPort
) {

    fun execute(email: UserEmail): Result<Unit, FailureUserNotFound> {
        return runCatching {
            userFoundByEmailRepositoryPort.execute(email)
        }.mapError {
            FailureUserNotFound
        }.andThen { exists ->
            if (!exists) Ok(Unit) else Err(FailureUserNotFound)
        }
    }

    object FailureUserNotFound
}
