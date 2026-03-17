package com.example.socialdemoapp.ui.posts

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.socialdemoapp.ui.common.PostsFeed
import com.example.socialdemoapp.ui.common.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostsScreen(
    postsViewModel: PostsViewModel,
    onUserClick: (String) -> Unit,
    onPostClick: (String) -> Unit
) {
    val uiState by postsViewModel.uiState.collectAsState()

    Column(Modifier.fillMaxSize()) {
        PullToRefreshBox(
            isRefreshing = postsViewModel.isRefreshing,
            onRefresh = { postsViewModel.getPosts(true) }
        ) {
            when (uiState) {
                is UiState.Error -> {
                    Text((uiState as UiState.Error).message)
                }

                UiState.Loading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                is UiState.Success -> {
                    val posts = (uiState as UiState.Success<List<PostWithUserUiState>>).data
                    LazyColumn() {
                        items(posts) { post ->
                            PostsFeed(
                                post,
                                { onUserClick(post.userId) },
                                { onPostClick(post.postId) })
                        }
                    }
                }
            }
        }
    }
}