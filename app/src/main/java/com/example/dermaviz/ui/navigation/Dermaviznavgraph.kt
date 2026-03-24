package com.example.dermaviz.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dermaviz.ui.screens.*
import com.example.dermaviz.ui.screens.SkinProfileQuestionnaireScreen
@Composable
fun DermavizNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController    = navController,
        startDestination = Screen.Welcome.route
    ) {
        composable(Screen.Welcome.route)       { WelcomeScreen(navController) }
        composable(Screen.Login.route)         { LoginScreen(navController) }
        composable(Screen.Register.route)      { RegisterScreen(navController) }
        composable(Screen.Home.route)          { HomeScreen(navController) }
        composable(Screen.Analysis.route)      { AnalysisScreen(navController) }
        composable(Screen.Result.route)        { ResultScreen(navController) }
        composable(Screen.History.route)       { HistoryScreen(navController) }
        composable(Screen.Chatbot.route)       { ChatbotScreen(navController) }
        composable(Screen.Profile.route)       { ProfileScreen(navController) }
        composable(Screen.Questionnaire.route) { SkinProfileQuestionnaireScreen(navController)
        }
    }
}