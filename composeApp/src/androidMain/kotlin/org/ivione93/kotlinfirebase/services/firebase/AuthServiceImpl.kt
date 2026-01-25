package org.ivione93.kotlinfirebase.services.firebase

class AuthServiceImpl: AuthService {
    private val firebaseAuth = FirebaseAuthService()

    override suspend fun login(email: String, password: String): Result<Unit> {
        return firebaseAuth.login(email, password)
    }

    override suspend fun register(email: String, password: String): Result<Unit> {
        return firebaseAuth.register(email, password)
    }

    override suspend fun logout() {
        return firebaseAuth.logout()
    }

}