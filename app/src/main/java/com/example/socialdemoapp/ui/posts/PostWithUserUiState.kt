package com.example.socialdemoapp.ui.posts

data class PostWithUserUiState(
    val userId: String,
    val postId: String,
    val body: String,
    val title: String,
    val nameHeader: String
)
