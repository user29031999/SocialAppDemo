package com.example.socialdemoapp.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.socialdemoapp.ui.posts.PostWithUserUiState

@Composable
fun PostsFeed(
    post: PostWithUserUiState,
    onUserProfileClick: ((String) -> Unit)? = null,
    onPostClick: (String) -> Unit
) {
    val usernameModifier =
        if (onUserProfileClick == null) {
            Modifier
        } else {
            Modifier.clickable { onUserProfileClick(post.userId) }
        }

    Box(
        Modifier
            .fillMaxWidth()
            .padding(6.dp)
    ) {
        Column(
            Modifier
                .padding(6.dp)
                .fillMaxWidth()
                .clickable { onPostClick(post.postId) }
        ) {
            Text(
                text = post.nameHeader,
                style = MaterialTheme.typography.titleSmall,
                modifier = usernameModifier
            )
            Text(
                post.title,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(5.dp))
            Text(post.body, style = MaterialTheme.typography.bodyMedium)
        }
    }
    HorizontalDivider()
}