package com.example.skillexchange.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skillexchange.data.models.Message
import com.example.skillexchange.data.repositories.ChatRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ChatViewModel(private val chatRepository: ChatRepository = ChatRepository()) : ViewModel() {

    fun getMessages(chatId: String): StateFlow<List<Message>> = chatRepository.getMessages(chatId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun sendMessage(chatId: String, message: Message) {
        viewModelScope.launch {
            try {
                chatRepository.sendMessage(chatId, message)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
