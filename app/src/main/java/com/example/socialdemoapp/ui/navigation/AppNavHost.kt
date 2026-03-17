package com.example.socialdemoapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.socialdemoapp.data.PostsRepository
import com.example.socialdemoapp.data.UserRepository
import com.example.socialdemoapp.ui.posts.PostDetailsScreen
import com.example.socialdemoapp.ui.posts.PostDetailsViewModel
import com.example.socialdemoapp.ui.posts.PostsScreen
import com.example.socialdemoapp.ui.posts.PostsViewModel
import com.example.socialdemoapp.ui.user.UserProfileScreen
import com.example.socialdemoapp.ui.user.UserProfileViewModel

@Composable
fun AppNavHost(
    navHostController: NavHostController,
    postsRepository: PostsRepository,
    usersRepository: UserRepository
) {
    NavHost(navHostController, startDestination = PostsRoutes) {
        composable<PostsRoutes> {
            val postsViewModel = PostsViewModel(postsRepository)
            PostsScreen(
                postsViewModel,
                { userId -> navHostController.navigate(UserProfileRoute(userId)) },
                { postId -> navHostController.navigate(PostDetailsRoute(postId)) })
        }

        composable<UserProfileRoute> { backstackEntry ->
            val userId = backstackEntry.toRoute<UserProfileRoute>().userId
            val userProfileViewModel =
                UserProfileViewModel(usersRepository, postsRepository, userId)
            UserProfileScreen(
                userProfileViewModel,
                { postId -> navHostController.navigate(PostDetailsRoute(postId)) })
        }

        composable<PostDetailsRoute> { backstackEntry ->
            val postId = backstackEntry.toRoute<PostDetailsRoute>().postId
            val postDetailsViewModel = PostDetailsViewModel(postsRepository, postId)
            PostDetailsScreen(postDetailsViewModel)
        }
    }
}