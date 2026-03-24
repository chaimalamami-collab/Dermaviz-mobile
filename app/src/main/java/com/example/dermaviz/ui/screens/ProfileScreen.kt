package com.example.dermaviz.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dermaviz.ui.navigation.Screen
import com.example.dermaviz.ui.theme.*

@Composable
fun ProfileScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = BackgroundCream,
        bottomBar      = { DermavizBottomBar(navController) }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues).verticalScroll(scrollState)) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(colors = listOf(GradientTop, GradientCenter)),
                        shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)
                    )
                    .padding(top = 32.dp, bottom = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(modifier = Modifier.size(80.dp).clip(CircleShape).background(SoftPink), contentAlignment = Alignment.Center) {
                        Text("C", style = MaterialTheme.typography.headlineMedium.copy(fontSize = 34.sp), color = CardWhite)
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("Chaima Ben Ali", style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp), color = BackgroundCream)
                    Spacer(Modifier.height(4.dp))
                    Text("chaima@email.com", style = MaterialTheme.typography.bodySmall, color = BackgroundCream.copy(alpha = 0.6f))
                }
            }

            Spacer(Modifier.height(24.dp))

            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("5",  "Analyses",   Modifier.weight(1f))
                StatCard("78", "Score moy.", Modifier.weight(1f))
                StatCard("2",  "Produits",   Modifier.weight(1f))
            }

            Spacer(Modifier.height(28.dp))

            Column(modifier = Modifier.padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {

                SectionLabel("MON COMPTE")
                Spacer(Modifier.height(4.dp))
                MenuItem(Icons.Outlined.Person,        "Informations personnelles") {}
                MenuItem(Icons.Outlined.Notifications, "Notifications")             {}
                MenuItem(Icons.Outlined.Lock,          "Sécurité & Mot de passe")  {}

                Spacer(Modifier.height(8.dp))
                SectionLabel("APPLICATION")
                Spacer(Modifier.height(4.dp))
                MenuItem(Icons.Outlined.History,        "Historique des analyses") { navController.navigate(Screen.History.route) }
                MenuItem(Icons.Outlined.FavoriteBorder, "Produits sauvegardés")    {}
                MenuItem(Icons.Outlined.HelpOutline,    "Aide & Support")          {}

                Spacer(Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SoftPink.copy(alpha = 0.12f))
                        .clickable {
                            navController.navigate(Screen.Welcome.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Se déconnecter", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), color = SoftPink)
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Box(modifier = modifier.clip(RoundedCornerShape(16.dp)).background(CardWhite).padding(vertical = 16.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.titleLarge.copy(fontSize = 22.sp), color = BrownDark)
            Spacer(Modifier.height(2.dp))
            Text(label, style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp), color = BrownPrimary.copy(alpha = 0.6f))
        }
    }
}

@Composable
private fun MenuItem(icon: ImageVector, label: String, onClick: () -> Unit) {
    Row(
        modifier          = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(CardWhite).clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = BrownPrimary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(14.dp))
        Text(label, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium), color = TextDark, modifier = Modifier.weight(1f))
        Icon(Icons.Outlined.ArrowForwardIos, null, tint = BrownPrimary.copy(alpha = 0.3f), modifier = Modifier.size(14.dp))
    }
}

@Composable
private fun SectionLabel(title: String) {
    Text(title, style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Medium), color = BrownPrimary.copy(alpha = 0.55f))
}