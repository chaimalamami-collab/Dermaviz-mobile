package com.example.dermaviz.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.*
import com.example.dermaviz.ui.screens.*
import com.example.dermaviz.ui.navigation.Screen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController    = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }

        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }

        composable(Screen.Analysis.route) {
            AnalysisScreen(navController)
        }

        composable(Screen.Result.route) {
            ResultScreen(navController)
        }

        composable(Screen.History.route) {
            HistoryScreen(navController)
        }

        composable(Screen.Profile.route) {
            ProfileScreen(navController)
        }

        composable(Screen.Chatbot.route) {
            ChatbotScreen(navController)
        }

        // ✅ Nouveau
        composable(Screen.Questionnaire.route) {
            SkinProfileQuestionnaireScreen(navController)
        }
    }
}