package org.ivione93.kotlinfirebase.services.ai

interface AILogicService {
    suspend fun generateText(prompt: String): String
}