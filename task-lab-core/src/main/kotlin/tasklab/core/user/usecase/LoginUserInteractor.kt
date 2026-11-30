package tasklab.core.user.usecase

import com.github.michaelbull.result.Err
import com.github.michaelbull.result.Ok
import com.github.michaelbull.result.Result
import com.github.michaelbull.result.onErr
import tasklab.core.user.domainService.EmailExistCheckDomainService

class LoginUserInteractor(
    private val emailExistCheckDomainService: EmailExistCheckDomainService
) : LoginUserUseCase {

    override fun execute(input: LoginUserUseCase.Input): Result<Unit, Unit> {
        // 送信されたemailアドレスが存在するのか？
        emailExistCheckDomainService.execute(input.email).onErr {
            return Err(Unit)
        }
        // パスワードを変換する
        // パスワードのハッシュ値をDBに保存されているハッシュ値と比較する
        return Ok(Unit)
    }
}
