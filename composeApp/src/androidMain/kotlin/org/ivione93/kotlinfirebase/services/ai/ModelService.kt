package org.ivione93.kotlinfirebase.services.ai

import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend

class ModelService {

    // Initialize the Gemini Developer API backend service
    // Create a `GenerativeModel` instance with a model that supports your use case
    private val model = Firebase.ai(backend = GenerativeBackend.googleAI())
        .generativeModel("gemini-3-flash-preview")

    suspend fun generateText(prompt: String): String? {
        val response = model.generateContent(prompt)
        return response.text
    }
}