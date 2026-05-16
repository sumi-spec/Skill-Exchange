package com.example.skillexchange.utils

import com.google.ai.client.generativeai.GenerativeModel

class GeminiService(apiKey: String) {
    private val model = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = apiKey
    )

    suspend fun matchSkills(userSkills: List<String>, posts: List<String>): String? {
        val prompt = "Based on these user skills: ${userSkills.joinToString()}, " +
                "which of these needs are a good match? Needs: ${posts.joinToString(". ")}. " +
                "Provide a brief matching summary."
        
        return try {
            val response = model.generateContent(prompt)
            response.text
        } catch (e: Exception) {
            null
        }
    }

    suspend fun translateText(text: String, targetLanguage: String): String? {
        val prompt = "Translate the following text to $targetLanguage: $text"
        return try {
            val response = model.generateContent(prompt)
            response.text
        } catch (e: Exception) {
            null
        }
    }
}
