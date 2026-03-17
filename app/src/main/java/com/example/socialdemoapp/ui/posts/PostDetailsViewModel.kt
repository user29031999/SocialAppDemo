package com.example.socialdemoapp.ui.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.socialdemoapp.data.PostsRepository
import com.example.socialdemoapp.model.PostWithComments
import com.example.socialdemoapp.ui.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostDetailsViewModel(val postsRepository: PostsRepository, val postId: String) : ViewModel() {
    private val _postDetailsState: MutableStateFlow<UiState<PostDetailsUiState>> =
        MutableStateFlow(UiState.Loading)
    val postDetailsState = _postDetailsState.asStateFlow()

    init {
        fetchPostWithComments()
    }

    fun fetchPostWithComments() {
        _postDetailsState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val post = postsRepository.getPostWithComments(postId)
                _postDetailsState.value = UiState.Success(
                    PostDetailsUiState(
                        body = post.body,
                        title = post.title,
                        comments = post.comments
                    )
                )
            } catch (e: Exception) {
                _postDetailsState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}