package com.example.skillexchange.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skillexchange.data.models.Post
import com.example.skillexchange.data.repositories.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class PostState {
    data object Idle : PostState()
    data object Loading : PostState()
    data object Success : PostState()
    data class Error(val message: String) : PostState()
}

class PostViewModel(private val postRepository: PostRepository = PostRepository()) : ViewModel() {
    private val _postState = MutableStateFlow<PostState>(PostState.Idle)
    val postState = _postState.asStateFlow()

    fun createPost(post: Post) {
        viewModelScope.launch {
            _postState.value = PostState.Loading
            try {
                postRepository.createPost(post)
                _postState.value = PostState.Success
            } catch (e: Exception) {
                _postState.value = PostState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
