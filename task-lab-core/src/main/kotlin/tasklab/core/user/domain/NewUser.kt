package tasklab.core.user.domain

class NewUser(
    val name: UserName,
    val email: UserEmail,
    val hashedPassword: HashedPassword,
)
