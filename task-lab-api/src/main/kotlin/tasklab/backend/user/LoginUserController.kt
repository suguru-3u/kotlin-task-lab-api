package tasklab.backend.user

import com.github.michaelbull.result.getOrElse
import com.github.michaelbull.result.runCatching
import org.apache.coyote.BadRequestException
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import tasklab.core.user.domain.RawPassword
import tasklab.core.user.domain.UserEmail
import tasklab.core.user.usecase.LoginUserUseCase

@RestController
@RequestMapping("/api/v1/auth/login")
class LoginUserController(
    private val loginUserUseCase: LoginUserUseCase
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun execute(@RequestBody request: Request) {
        val input = runCatching {
            LoginUserUseCase.Input(
                email = UserEmail(request.email),
                password = RawPassword(request.password)
            )
        }.getOrElse {
            throw BadRequestException("Invalid email or password format")
        }

        loginUserUseCase.execute(input).getOrElse {
            throw IllegalArgumentException("Login failed")
        }
    }

    class Request(
        val email: String,
        val password: String
    )
}
