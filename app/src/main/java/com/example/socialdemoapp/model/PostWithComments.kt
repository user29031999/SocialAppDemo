package com.example.socialdemoapp.model

data class PostWithComments(
    val body: String,
    val id: Int,
    val title: String,
    val userId: Int,
    val comments: List<Comment>
)
