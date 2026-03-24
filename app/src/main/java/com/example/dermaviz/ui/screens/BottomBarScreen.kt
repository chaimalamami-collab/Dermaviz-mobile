package com.example.dermaviz.ui.screens
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.dermaviz.ui.navigation.Screen
import com.example.dermaviz.ui.theme.*

@Composable
fun DermavizBottomBar(navController: NavController) {

    data class NavItem(val icon: ImageVector, val label: String, val route: String)

    val backStack    by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    val items = listOf(
        NavItem(Icons.Outlined.Home,    "Accueil",    Screen.Home.route),
        NavItem(Icons.Outlined.Search,  "Analyse",    Screen.Analysis.route),
        NavItem(Icons.Outlined.Chat,    "Chat",       Screen.Chatbot.route),
        NavItem(Icons.Outlined.History, "Historique", Screen.History.route),
        NavItem(Icons.Outlined.Person,  "Profil",     Screen.Profile.route)
    )

    NavigationBar(containerColor = CardWhite, tonalElevation = 0.dp) {
        items.forEach { item ->
            NavigationBarItem(
                icon     = { Icon(item.icon, contentDescription = item.label) },
                label    = { Text(item.label, style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp)) },
                selected = currentRoute == item.route,
                onClick  = {
                    navController.navigate(item.route) {
                        popUpTo(Screen.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState    = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor   = SoftPink,
                    unselectedIconColor = BrownPrimary.copy(alpha = 0.45f),
                    selectedTextColor   = SoftPink,
                    unselectedTextColor = BrownPrimary.copy(alpha = 0.45f),
                    indicatorColor      = SoftPink.copy(alpha = 0.15f)
                )
            )
        }
    }
}