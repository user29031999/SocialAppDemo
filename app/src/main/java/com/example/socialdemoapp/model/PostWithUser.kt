package com.example.socialdemoapp.model

data class PostWithUser(
    val userId: String,
    val postId: String,
    val body: String,
    val title: String,
    val name: String,
    val username: String,
)
