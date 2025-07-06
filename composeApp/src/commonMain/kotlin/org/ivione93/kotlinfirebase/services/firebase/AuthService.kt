package org.ivione93.kotlinfirebase.services.firebase

interface AuthService {
    suspend fun login(email: String, password: String): Result<Unit>
}