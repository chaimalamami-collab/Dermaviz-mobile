package com.example.dermaviz.ui.navigation

sealed class Screen(val route: String) {
    object Welcome       : Screen("welcome")
    object Login         : Screen("login")
    object Register      : Screen("register")
    object Home          : Screen("home")
    object Analysis      : Screen("analysis")
    object Result        : Screen("result")
    object History       : Screen("history")
    object Chatbot       : Screen("chatbot")
    object Profile       : Screen("profile")
    object Questionnaire : Screen("questionnaire")
}