package org.ivione93.kotlinfirebase.services.firebase.firestore

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import org.ivione93.kotlinfirebase.model.User

class FirebaseFirestoreService {

    private val db = FirebaseFirestore.getInstance()

    suspend fun saveUser(user: User): Result<Unit> {
        return try {
            val userMap = mapOf(
                "name" to user.name,
                "surname" to user.surname,
                "birth" to user.birth,
                "email" to user.email
            )
            db.collection("users")
                .document(user.email).set(userMap).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}