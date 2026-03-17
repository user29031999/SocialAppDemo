package com.example.socialdemoapp.data

import com.example.socialdemoapp.data.remote.RetrofitClient
import com.example.socialdemoapp.data.remote.dto.posts.PostDto
import com.example.socialdemoapp.data.remote.dto.user.UserDto
import com.example.socialdemoapp.model.Comment
import com.example.socialdemoapp.model.PostWithComments
import com.example.socialdemoapp.model.PostWithUser
import com.example.socialdemoapp.ui.posts.PostWithUserUiState
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class PostsRepository() {
    suspend fun getPosts(): List<PostDto> {
        return RetrofitClient.api.getPosts()
    }

    suspend fun getPostByPostId(postId: String): PostDto {
        return RetrofitClient.api.getPostByPostId(postId)
    }

    suspend fun getPostsWithUser(): List<PostWithUser> = coroutineScope {
        val postsDeferred = async {
            getPosts()
        }
        val usersDeferred = async {
            getUsers()
        }

        val posts = postsDeferred.await()
        val users = usersDeferred.await()

        val usersMap = users.associateBy { it.id }

        posts.map { post ->
            PostWithUser(
                post.userId.toString(),
                post.id.toString(),
                post.body,
                post.title,
                usersMap[post.userId]?.name ?: "Name not found",
                usersMap[post.userId]?.username ?: "Username not found",
            )
        }
    }

    suspend fun getPostsByUser(userId: String): List<PostWithUser> = coroutineScope {
        val postsDeferred = async { RetrofitClient.api.getPostsByUserId(userId) }
        val posts = postsDeferred.await()

        val userDeferred = async { RetrofitClient.api.getUserById(userId) }
        val user = userDeferred.await()

        return@coroutineScope posts.map { post ->
            PostWithUser(
                userId = post.userId.toString(),
                body = post.body,
                title = post.title,
                name = user.name,
                username = user.username,
                postId = post.id.toString(),
            )
        }
    }

    suspend fun getPostWithComments(postId: String): PostWithComments = coroutineScope {
        val postByIdDeferred = async { getPostByPostId(postId) }
        val commentsByPostId = async { RetrofitClient.api.getCommentsByPostId(postId) }

        val post = postByIdDeferred.await()
        val comments = commentsByPostId.await()

        return@coroutineScope PostWithComments(
            body = post.body,
            id = post.id,
            title = post.title,
            userId = post.userId,
            comments = comments.map {
                Comment(
                    body = it.body,
                    email = it.email,
                    id = it.id,
                    name = it.name,
                    postId = it.postId
                )
            }
        )
    }

    suspend fun getUsers(): List<UserDto> {
        return RetrofitClient.api.getAllUsers()
    }
}