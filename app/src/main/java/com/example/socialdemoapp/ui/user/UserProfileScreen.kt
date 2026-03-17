package com.example.socialdemoapp.ui.user

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.socialdemoapp.ui.common.PostsFeed
import com.example.socialdemoapp.ui.common.UiState

@Composable
fun UserProfileScreen(userProfileViewModel: UserProfileViewModel, onPostClick: (String) -> Unit) {
    val userProfileUiState by userProfileViewModel.userProfileState.collectAsState()

    Column(Modifier.fillMaxSize()) {
        when (userProfileUiState) {
            is UiState.Error<*> -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text((userProfileUiState as UiState.Error<*>).message)
                }
            }

            UiState.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success<*> -> {
                val userProfile = (userProfileUiState as UiState.Success<UserProfileUiState>).data
                LazyColumn(
                    Modifier
                        .fillMaxSize()
                ) {
                    item {
                        UserHeader(userProfile)
                    }

                    items(userProfile.postsByUser) { post ->
                        PostsFeed(post) { onPostClick(post.postId) }
                    }
                }
            }
        }
    }
}

@Composable
fun UserHeader(userProfile: UserProfileUiState) {
    Box(
        Modifier
            .fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("@${userProfile.username} | ${userProfile.name}")
            HorizontalDivider()
            Text(style = MaterialTheme.typography.titleMedium, text = "Contact")
            Text(userProfile.website)
            Text(userProfile.email)
            Text(userProfile.phone)
            HorizontalDivider()
            Text(style = MaterialTheme.typography.titleMedium, text = "Address")
            Text(userProfile.address)
            HorizontalDivider()
            Text(style = MaterialTheme.typography.titleMedium, text = "Company")
            Text(userProfile.companyName)
            Text(userProfile.companySlogan)
            Text(userProfile.companyBs)
        }
    }
}