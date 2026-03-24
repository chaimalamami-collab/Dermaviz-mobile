package com.example.dermaviz.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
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
fun ResultScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = BackgroundCream,
        bottomBar      = { DermavizBottomBar(navController) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            // Barre de navigation supérieure pro
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.background(Color.White, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = BrownPrimary)
                }
                Spacer(Modifier.width(16.dp))
                Text(
                    text = "Résultats IA",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = BrownDark
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 24.dp)
            ) {

                // Carte de Score (Design Premium)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                ) {
                    Box(
                        modifier = Modifier
                            .background(
                                brush = Brush.linearGradient(
                                    colors = listOf(BrownPrimary, BrownDark)
                                )
                            )
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "SCORE DE SANTÉ CUTANÉE", 
                                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp), 
                                color = Color.White.copy(alpha = 0.7f)
                            )
                            Spacer(Modifier.height(16.dp))
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    "84", 
                                    style = MaterialTheme.typography.headlineLarge.copy(fontSize = 72.sp, fontWeight = FontWeight.Bold), 
                                    color = Color.White
                                )
                                Text(
                                    "/100", 
                                    modifier = Modifier.padding(bottom = 16.dp),
                                    style = MaterialTheme.typography.titleMedium, 
                                    color = Color.White.copy(alpha = 0.5f)
                                )
                            }
                            Spacer(Modifier.height(16.dp))
                            Surface(
                                color = Color.White.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("EXCELLENT ÉTAT", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(32.dp))

                // Section Type de Peau
                Text("TYPE DE PEAU DÉTECTÉ", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = BrownPrimary)
                Spacer(Modifier.height(16.dp))
                ResultCard("🌿", "Peau Normale à Mixte", "Équilibre sain, légère brillance sur la zone T.")

                Spacer(Modifier.height(32.dp))

                // Section Problèmes Cutanés
                Text("ANALYSE DÉTAILLÉE", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = BrownPrimary)
                Spacer(Modifier.height(16.dp))
                
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ResultCard("💧", "Hydratation", "Niveau optimal (92%)")
                    ResultCard("☀️", "Sensibilité UV", "Légère pigmentation détectée")
                    ResultCard("✨", "Éclat", "Texture de peau lisse et uniforme")
                }

                Spacer(Modifier.height(32.dp))

                // Recommandations (Design Clean)
                Text("PROTOCOLE DE SOIN CONSEILLÉ", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = BrownPrimary)
                Spacer(Modifier.height(16.dp))
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        listOf(
                            "Nettoyant doux à base d'eau thermale",
                            "Sérum antioxydant à la vitamine C",
                            "Protection solaire SPF 50 quotidienne",
                            "Hydratation légère matin et soir"
                        ).forEach { recommendation ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = BrownPrimary, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(12.dp))
                                Text(recommendation, style = MaterialTheme.typography.bodyMedium, color = TextDark)
                            }
                        }
                    }
                }

                Spacer(Modifier.height(40.dp))

                // Boutons d'action finaux
                Button(
                    onClick  = { navController.navigate(Screen.Chatbot.route) },
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    shape    = RoundedCornerShape(20.dp),
                    colors   = ButtonDefaults.buttonColors(containerColor = SoftPink)
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null)
                    Spacer(Modifier.width(12.dp))
                    Text("DISCUTER AVEC L'EXPERT IA", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = CardWhite)
                }

                Spacer(Modifier.height(16.dp))
                
                OutlinedButton(
                    onClick  = { navController.navigate(Screen.History.route) },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape    = RoundedCornerShape(20.dp),
                    colors   = ButtonDefaults.outlinedButtonColors(contentColor = BrownPrimary)
                ) {
                    Text("ENREGISTRER DANS L'HISTORIQUE", style = MaterialTheme.typography.bodyMedium)
                }

                Spacer(Modifier.height(40.dp))
            }
        }
    }
}

@Composable
private fun ResultCard(emoji: String, title: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier          = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).background(BackgroundCream),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, fontSize = 24.sp)
            }
            Spacer(Modifier.width(20.dp))
            Column {
                Text(title, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = BrownPrimary.copy(alpha = 0.6f))
                Text(value, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = BrownDark)
            }
        }
    }
}
