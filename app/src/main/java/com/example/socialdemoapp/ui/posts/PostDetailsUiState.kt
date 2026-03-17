package com.example.socialdemoapp.ui.posts

import com.example.socialdemoapp.model.Comment

data class PostDetailsUiState(
    val body: String,
    val title: String,
    val comments: List<Comment>
)
