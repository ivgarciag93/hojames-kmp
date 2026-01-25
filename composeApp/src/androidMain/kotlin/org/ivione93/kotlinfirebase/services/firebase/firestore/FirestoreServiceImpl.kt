package org.ivione93.kotlinfirebase.services.firebase.firestore

import org.ivione93.kotlinfirebase.model.User

class FirestoreServiceImpl : FirestoreService {
    private val firestore = FirebaseFirestoreService()

    override suspend fun saveUser(user: User): Result<Unit> {
        return firestore.saveUser(user)
    }
}