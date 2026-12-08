package tasklab.core.user.domain

class User private constructor(
    val id: Long,
    val name: UserName,
    val email: UserEmail,
    val password: HashedPassword
) {
    companion object {
        fun fromRepository(
            id: Long,
            name: String,
            email: String,
            password: String
        ): User {
            return User(
                id = id,
                name = UserName.of(name),
                email = UserEmail(email),
                password = HashedPassword(password)
            )
        }
    }
}
