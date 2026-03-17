package com.example.socialdemoapp.ui.user

import com.example.socialdemoapp.ui.posts.PostWithUserUiState

data class UserProfileUiState(
    val address: String,
    val companyName: String,
    val companyBs: String,
    val companySlogan: String,
    val email: String,
    val name: String,
    val phone: String,
    val username: String,
    val website: String,
    val postsByUser: List<PostWithUserUiState>
)
