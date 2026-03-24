package com.example.dermaviz.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dermaviz.ui.navigation.Screen
import com.example.dermaviz.ui.theme.*

@Composable
fun HomeScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = BackgroundCream,
        bottomBar      = { DermavizBottomBar(navController) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            // Top Bar Professionnelle
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(BrownPrimary.copy(alpha = 0.1f))
                            .clickable { navController.navigate(Screen.Profile.route) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = BrownPrimary)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text  = "Bonjour,",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextDark.copy(alpha = 0.5f)
                        )
                        Text(
                            text  = "Chaima ✨",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 22.sp
                            ),
                            color = BrownDark
                        )
                    }
                }
                IconButton(
                    onClick = { /* Notifications */ },
                    modifier = Modifier.background(Color.White, CircleShape)
                ) {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = BrownPrimary)
                }
            }

            Spacer(Modifier.height(32.dp))

            // Bannière d'Analyse (Design Médical / Pro)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(BrownPrimary, BrownDark)
                            )
                        )
                        .padding(28.dp)
                ) {
                    Column {
                        Surface(
                            color = Color.White.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = "ANALYSE IA",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text  = "Scannez votre peau",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text  = "Obtenez un diagnostic précis et des recommandations personnalisées.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Spacer(Modifier.height(24.dp))
                        Button(
                            onClick = { navController.navigate(Screen.Analysis.route) },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                        ) {
                            Text(
                                text  = "Démarrer l'analyse",
                                color = BrownPrimary,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            Text(
                text  = "Services de santé",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = BrownDark
            )
            Spacer(Modifier.height(20.dp))

            // Grille de services (Clean Design)
            val actions = listOf(
                Triple("📷", "Nouvelle Analyse", { navController.navigate(Screen.Analysis.route) }),
                Triple("📊", "Suivi Historique", { navController.navigate(Screen.History.route) }),
                Triple("💬", "Assistant IA", { navController.navigate(Screen.Chatbot.route) }),
                Triple("🧴", "Ma Routine", { /* Routine */ })
            )

            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                actions.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        row.forEach { (emoji, label, onClick) ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable(onClick = onClick),
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(containerColor = CardWhite),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp),
                                    horizontalAlignment = Alignment.Start
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(BackgroundCream),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(emoji, fontSize = 22.sp)
                                    }
                                    Spacer(Modifier.height(16.dp))
                                    Text(
                                        text  = label,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = BrownDark
                                    )
                                }
                            }
                        }
                    }
                }
            }
            
            Spacer(Modifier.height(32.dp))
        }
    }
}
