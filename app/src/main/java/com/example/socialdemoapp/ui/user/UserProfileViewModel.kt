package com.example.socialdemoapp.ui.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.socialdemoapp.data.PostsRepository
import com.example.socialdemoapp.data.UserRepository
import com.example.socialdemoapp.ui.common.UiState
import com.example.socialdemoapp.ui.posts.PostWithUserUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserProfileViewModel(
    val userRepository: UserRepository,
    val postsRepository: PostsRepository,
    private val userId: String
) :
    ViewModel() {
    private val _userProfileState = MutableStateFlow<UiState<UserProfileUiState>>(UiState.Loading)
    val userProfileState = _userProfileState.asStateFlow()

    init {
        fetchUserById()
    }

    fun fetchUserById() {
        _userProfileState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val userDetails = userRepository.getUserById(userId)
                val posts = postsRepository.getPostsByUser(userId)

                val postsByUser = posts.map {
                    PostWithUserUiState(
                        it.userId,
                        body = it.body,
                        title = it.title,
                        nameHeader = "@${it.username} (${it.name})",
                        postId = it.postId,
                    )
                }

                _userProfileState.value = UiState.Success(
                    UserProfileUiState(
                        address = userDetails.address,
                        companyName = userDetails.companyName,
                        companyBs = userDetails.companyBs,
                        companySlogan = userDetails.companySlogan,
                        email = userDetails.email,
                        name = userDetails.name,
                        phone = userDetails.phone,
                        username = userDetails.username,
                        website = userDetails.website,
                        postsByUser = postsByUser
                    )
                )
            } catch (e: Exception) {
                _userProfileState.value = UiState.Error(e.message ?: "Uknown error")
            }
        }
    }
}