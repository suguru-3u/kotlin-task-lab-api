package tasklab.core.user.domainService

import com.github.michaelbull.result.Result
import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok

import com.github.michaelbull.result.orElse
import com.github.michaelbull.result.runCatching
import jakarta.inject.Named
import tasklab.core.user.domain.UserEmail

@Named
class UserFoundByEmailDomainService {

    fun execute(email: UserEmail): Result<Unit, FailureUserNotFound> {
        return runCatching {
            // Logic to find user by email
        }.orElse {
            Err(FailureUserNotFound)
        }
    }

    object FailureUserNotFound
}
