package tasklab.backend.user

import io.kotest.core.extensions.ApplyExtension
import io.kotest.core.spec.style.FreeSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.shouldBe
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.context.annotation.Import
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post
import tasklab.backend.MySqlContainerConfig
import tools.jackson.databind.ObjectMapper

@SpringBootTest
@ApplyExtension(SpringExtension::class)
@Import(MySqlContainerConfig::class)
@AutoConfigureMockMvc
class LoginUserControllerTest(
    val jdbcTemplate: JdbcTemplate,
    val mockMvc: MockMvc,
    val objectMapper: ObjectMapper,
    private val passwordEncoder: PasswordEncoder
) : FreeSpec({
    this as LoginUserControllerTest

    "ログインが成功すること" {
        beforeCreateUser()
        val request = LoginUserController.Request(
            email = "login-test@test.com",
            password = "password"
        )

        val result = mockMvc.post("/api/v1/auth/login") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }

        result.andReturn().response.status shouldBe HttpStatus.OK.value()

    }
}) {
    private fun beforeCreateUser() {
        val password = passwordEncoder.encode("password")
        val sql = "INSERT INTO users (name, email, password)  VALUES (?, ?, ?)"
        jdbcTemplate.update(
            sql,
            "login-test",
            "login-test@test.com",
            password
        )
    }
}
