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
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post
import tasklab.backend.MySqlContainerConfig
import tasklab.backend.RegisterTaskControllerTest
import tasklab.backend.user.RegisterUserController.Request
import tools.jackson.databind.ObjectMapper

@SpringBootTest
@ApplyExtension(SpringExtension::class)
@Import(MySqlContainerConfig::class)
@AutoConfigureMockMvc
class RegisterUserControllerTest(
    val jdbcTemplate: JdbcTemplate,
    val mockMvc: MockMvc,
    val objectMapper: ObjectMapper
) : FreeSpec({
    this as RegisterUserControllerTest
    "ユーザーが登録できること" {
        val request = RegisterUserController.Request(
            name = "test",
            email = "test@test.com",
            password = "testPassword",
        )

        val beforeCount = getUser(request.email)
        val result = mockMvc.post("/api/v1/auth/signup") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }
        val afterCount = getUser(request.email)

        result.andReturn().response.status shouldBe HttpStatus.CREATED.value()
        afterCount shouldBe beforeCount + 1
    }
}) {
    private fun getUser(email: String): Int {
        return jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE email = ?",
            Int::class.java,
            email,
        ) ?: 0
    }
}
