package com.example.financestare.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.Activites.IntroActivity.Screens.IntroScreen
import com.example.financestare.ui.screens.HomeScreen
import com.example.financestare.viewmodel.FinanceViewModel

sealed class Screen(val route: String) {
    object Intro : Screen("intro")
    object Home : Screen("home")
}

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
    viewModel: FinanceViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Intro.route
    ) {
        composable(Screen.Intro.route) {
            IntroScreen(
                onStartClick = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Intro.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(viewModel = viewModel)
        }
    }
}
