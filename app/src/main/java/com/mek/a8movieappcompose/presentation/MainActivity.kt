package com.mek.a8movieappcompose.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mek.a8movieappcompose.presentation.movie_detail.views.MovieDetailScreen
import com.mek.a8movieappcompose.presentation.movies.views.MovieScreen
import com.mek.a8movieappcompose.presentation.ui.theme._8MovieAppComposeTheme
import com.mek.a8movieappcompose.util.Constants.IMDB_ID
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _8MovieAppComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                        val navController = rememberNavController()
                        NavHost(navController = navController, startDestination = Screen.MovieScreen.route) {
                            composable(route = Screen.MovieScreen.route) {
                                MovieScreen(navController = navController)
                            }

                            composable(route = Screen.MovieDetailScreen.route + "/{${IMDB_ID}}") {
                                MovieDetailScreen()
                            }
                        }
                    }
                }
            }
        }
    }
}
