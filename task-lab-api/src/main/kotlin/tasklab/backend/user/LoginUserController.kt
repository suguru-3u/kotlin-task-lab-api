package tasklab.backend.user

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/auth/login")
class LoginUserController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun execute() {

    }
}
