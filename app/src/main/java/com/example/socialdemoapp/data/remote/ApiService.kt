package com.example.socialdemoapp.data.remote

import com.example.socialdemoapp.data.remote.dto.comments.CommentDto
import com.example.socialdemoapp.data.remote.dto.posts.PostDto
import com.example.socialdemoapp.data.remote.dto.user.UserDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.QueryMap

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<PostDto>

    @GET("posts")
    suspend fun getPostsByUserId(@Query("userId") userId: String): List<PostDto>

    @GET("posts/{id}")
    suspend fun getPostByPostId(@Path("id") postId: String): PostDto

    @GET("comments")
    suspend fun getCommentsByPostId(@Query("postId") postId: String): List<CommentDto>

    @GET("users")
    suspend fun getAllUsers(): List<UserDto>

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") userId: String): UserDto
}