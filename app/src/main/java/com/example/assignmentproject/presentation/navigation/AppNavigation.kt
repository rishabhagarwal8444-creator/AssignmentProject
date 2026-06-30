package com.example.assignmentproject.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.assignmentproject.presentation.camera.CameraScreen
import com.example.assignmentproject.presentation.home.HomeScreen
import com.example.assignmentproject.presentation.splash.SplashScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onStartCamera = {navController.navigate(Screen.Camera.route)}
            )
        }

        composable(Screen.Camera.route) {
            CameraScreen()
        }
    }
}