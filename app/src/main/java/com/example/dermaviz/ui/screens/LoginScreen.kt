package com.example.dermaviz.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dermaviz.R
import com.example.dermaviz.ui.navigation.Screen
import com.example.dermaviz.ui.theme.*
import com.example.dermaviz.ui.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: AuthViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundCream)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // Header professionnel avec Dégradé Menthe et LOGO
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(GradientTop, GradientCenter)
                        ),
                        shape = RoundedCornerShape(bottomStart = 60.dp, bottomEnd = 60.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Affichage du Logo ic_logo.png
                    Surface(
                        color = Color.White.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier.size(80.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_logo),
                                contentDescription = "Logo",
                                modifier = Modifier.size(60.dp)
                            )
                        }
                    }
                    
                    Spacer(Modifier.height(16.dp))
                    
                    Text(
                        text  = "Dermaviz",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontSize = 42.sp, 
                            fontWeight = FontWeight.ExtraLight, 
                            letterSpacing = 4.sp
                        ),
                        color = CardWhite
                    )
                    Text(
                        text  = "VOTRE EXPERT PEAU",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 11.sp, 
                            letterSpacing = 5.sp,
                            fontWeight = FontWeight.Light
                        ),
                        color = CardWhite.copy(alpha = 0.7f)
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
            ) {
                Text(
                    text = "Connexion", 
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.SemiBold), 
                    color = BrownDark
                )
                Text(
                    text = "Accédez à votre diagnostic personnalisé", 
                    style = MaterialTheme.typography.bodyMedium, 
                    color = TextDark.copy(alpha = 0.6f)
                )

                Spacer(Modifier.height(32.dp))

                // Champ Email
                OutlinedTextField(
                    value = viewModel.email,
                    onValueChange = { viewModel.email = it },
                    label = { Text("Email professionnel") },
                    leadingIcon = { Icon(Icons.Default.Email, null, tint = BrownPrimary) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BrownPrimary,
                        unfocusedBorderColor = BrownPrimary.copy(alpha = 0.2f),
                        focusedLabelColor = BrownPrimary,
                        cursorColor = BrownPrimary
                    )
                )

                Spacer(Modifier.height(16.dp))

                // Champ Mot de passe
                OutlinedTextField(
                    value = viewModel.password,
                    onValueChange = { viewModel.password = it },
                    label = { Text("Mot de passe") },
                    leadingIcon = { Icon(Icons.Default.Lock, null, tint = BrownPrimary) },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BrownPrimary,
                        unfocusedBorderColor = BrownPrimary.copy(alpha = 0.2f),
                        focusedLabelColor = BrownPrimary,
                        cursorColor = BrownPrimary
                    )
                )

                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                    TextButton(onClick = {}) {
                        Text(
                            "Mot de passe oublié ?", 
                            style = MaterialTheme.typography.bodySmall, 
                            color = BrownPrimary
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                // Bouton Connexion (Sage Green)
                Button(
                    onClick = {
                        viewModel.login {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Login.route) { inclusive = true }
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrownPrimary)
                ) {
                    Text(
                        "Se connecter", 
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), 
                        color = Color.White
                    )
                }

                Spacer(Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Nouveau ici ? ",
                        style = MaterialTheme.typography.bodyMedium, 
                        color = TextDark.copy(alpha = 0.7f)
                    )
                    TextButton(
                        onClick = { navController.navigate(Screen.Register.route) },
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(
                            "S'inscrire", 
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), 
                            color = BrownPrimary
                        )
                    }
                }
            }
        }
    }
}
