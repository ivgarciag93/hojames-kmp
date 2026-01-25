package org.ivione93.kotlinfirebase.services.firebase.firestore

import org.ivione93.kotlinfirebase.model.User

interface FirestoreService {
    suspend fun saveUser(user: User): Result<Unit>
}