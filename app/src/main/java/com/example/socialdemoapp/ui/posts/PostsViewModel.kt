package com.example.socialdemoapp.ui.posts

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.socialdemoapp.data.PostsRepository
import com.example.socialdemoapp.ui.common.UiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PostsViewModel(val postsRepository: PostsRepository) : ViewModel() {
    var isRefreshing by mutableStateOf(false)
        private set
    private val _uiState: MutableStateFlow<UiState<List<PostWithUserUiState>>> = MutableStateFlow(
        UiState.Loading
    )
    val uiState = _uiState.asStateFlow()

    init {
        getPosts(false)
    }

    fun getPosts(refresh: Boolean = false) {
        if (!refresh) {
            _uiState.value = UiState.Loading
        }
        isRefreshing = refresh
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val posts = postsRepository.getPostsWithUser()
                _uiState.value = UiState.Success(
                    posts.map {
                        PostWithUserUiState(
                            it.userId,
                            it.postId,
                            it.body,
                            it.title,
                            "@${it.username} (${it.name})"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            } finally {
                isRefreshing = false
            }
        }
    }
}