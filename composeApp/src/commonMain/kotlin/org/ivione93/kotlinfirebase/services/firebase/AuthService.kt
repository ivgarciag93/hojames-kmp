package org.ivione93.kotlinfirebase.services.firebase

interface AuthService {
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun register(email: String, password: String): Result<Unit>
    suspend fun logout()
}