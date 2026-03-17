package com.example.socialdemoapp.ui.posts

import android.widget.Space
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.socialdemoapp.ui.common.UiState

@Composable
fun PostDetailsScreen(postDetailsViewModel: PostDetailsViewModel) {
    val postDetailsState by postDetailsViewModel.postDetailsState.collectAsState()

    Column() {
        when (postDetailsState) {
            is UiState.Error<*> -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text((postDetailsState as UiState.Error<*>).message)
                }
            }

            UiState.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success<*> -> {
                val postWithComments = (postDetailsState as UiState.Success).data
                LazyColumn() {
                    item {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(postWithComments.title)
                            Spacer(Modifier.size(6.dp))
                            Text(postWithComments.body)
                            HorizontalDivider()
                        }
                    }

                    items(postWithComments.comments) { comment ->
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text("${comment.email} says: ")
                            Spacer(Modifier.size(6.dp))
                            Text(comment.name)
                            Spacer(Modifier.size(6.dp))
                            Text(comment.body)
                            HorizontalDivider()
                        }
                    }
                }
            }
        }
    }
}