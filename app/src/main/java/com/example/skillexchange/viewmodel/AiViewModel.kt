package com.example.skillexchange.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skillexchange.utils.GeminiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AiViewModel : ViewModel() {
    // API key should be securely handled in production
    private val geminiService = GeminiService(apiKey = "YOUR_API_KEY") 

    private val _aiResponse = MutableStateFlow<String?>(null)
    val aiResponse = _aiResponse.asStateFlow()

    fun translate(text: String, lang: String) {
        viewModelScope.launch {
            _aiResponse.value = geminiService.translateText(text, lang)
        }
    }

    fun matchSkills(skills: List<String>, needs: List<String>) {
        viewModelScope.launch {
            _aiResponse.value = geminiService.matchSkills(skills, needs)
        }
    }
}
