package com.example.skillexchange.data.models

data class User(
    val uid: String = "",
    val name: String = "",
    val phone: String = "",
    val skills: List<String> = emptyList(),
    val location: String = "",
    val profileImageUrl: String? = null
)
