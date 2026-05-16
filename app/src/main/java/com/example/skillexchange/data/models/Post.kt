package com.example.skillexchange.data.models

import com.google.firebase.Timestamp

enum class PostType { OFFER, NEED }

data class Post(
    val id: String = "",
    val userId: String = "",
    val userName: String = "",
    val type: PostType = PostType.OFFER,
    val category: String = "",
    val description: String = "",
    val timestamp: Timestamp = Timestamp.now(),
    val location: String = ""
)
