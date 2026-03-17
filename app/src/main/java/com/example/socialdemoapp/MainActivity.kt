package com.example.socialdemoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.socialdemoapp.data.PostsRepository
import com.example.socialdemoapp.data.UserRepository
import com.example.socialdemoapp.ui.navigation.AppNavHost
import com.example.socialdemoapp.ui.theme.SocialDemoAppTheme

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val postsRepository = PostsRepository()
        val usersRepository = UserRepository()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SocialDemoAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
                    TopAppBar(
                        title = { Text("Social Media app") },
                        colors = topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            titleContentColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }) { innerPadding ->
                    Box(Modifier.padding(innerPadding)) {
                        AppNavHost(
                            rememberNavController(),
                            postsRepository,
                            usersRepository
                        )
                    }
                }
            }
        }
    }
}