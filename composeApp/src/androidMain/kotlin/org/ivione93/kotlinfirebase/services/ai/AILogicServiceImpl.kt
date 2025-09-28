package org.ivione93.kotlinfirebase.services.ai

class AILogicServiceImpl: AILogicService {

    private val modelService = ModelService()

    override suspend fun generateText(prompt: String): String {
        // Implement your AI logic here, for example, calling an AI API
        return "Generando respuesta para: $prompt" +
                "\n\n ${modelService.generateText(prompt)}"
    }
}