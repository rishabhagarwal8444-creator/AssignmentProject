package com.example.assignmentproject.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import com.example.assignmentproject.presentation.navigation.Screen
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(navController: NavHostController) {


    LaunchedEffect(Unit) {
        delay(2000.milliseconds)
        navController.navigate(Screen.Home.route){
            popUpTo(Screen.Splash.route) {
                inclusive = true
            }
        }
    }


    Column(

        modifier = Modifier.fillMaxSize().background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Splash Screen",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "AvatarX",
            style = MaterialTheme.typography.headlineLarge
        )



        Text(

            text = "Real-Time Virtual Try-On"

        )

    }

}