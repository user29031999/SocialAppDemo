package com.example.socialdemoapp.data.remote.dto.comments

data class CommentDto(
    val body: String,
    val email: String,
    val id: Int,
    val name: String,
    val postId: Int
)