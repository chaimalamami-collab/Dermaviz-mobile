package com.example.dermaviz.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dermaviz.R
import com.example.dermaviz.ui.navigation.Screen
import com.example.dermaviz.ui.theme.*

@Composable
fun WelcomeScreen(navController: NavController) {

    val pulseAnim = rememberInfiniteTransition(label = "pulse")
    val scale by pulseAnim.animateFloat(
        initialValue  = 1f,
        targetValue   = 1.05f,
        animationSpec = infiniteRepeatable(
            animation  = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors = listOf(GradientTop, GradientCenter, GradientBottom))),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 32.dp)
        ) {
            // Affichage du Logo
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(160.dp)
                    .scale(scale) // Animation légère
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_logo),
                    contentDescription = "Logo Dermaviz",
                    modifier = Modifier.size(120.dp)
                )
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text  = "Dermaviz",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 48.sp, 
                    fontWeight = FontWeight.ExtraLight, 
                    letterSpacing = 6.sp
                ),
                color = CardWhite
            )
            
            Text(
                text  = "EXPERT EN DERMO-COSMÉTIQUE",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 11.sp, 
                    letterSpacing = 4.sp,
                    fontWeight = FontWeight.Light
                ),
                color = CardWhite.copy(alpha = 0.7f)
            )

            Spacer(Modifier.height(64.dp))

            Button(
                onClick  = { navController.navigate(Screen.Login.route) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape    = RoundedCornerShape(16.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = CardWhite)
            ) {
                Text(
                    text  = "COMMENCER L'EXPÉRIENCE",
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
                    color = BrownPrimary
                )
            }

            Spacer(Modifier.height(24.dp))

            TextButton(onClick = { navController.navigate(Screen.Login.route) }) {
                Text(
                    text = "J'ai déjà un compte",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CardWhite.copy(alpha = 0.8f),
                    textDecoration = TextDecoration.Underline
                )
            }
        }
    }
}

// Extension pour faciliter le scale
fun Modifier.scale(scale: Float): Modifier = this.then(
    Modifier.graphicsLayer(scaleX = scale, scaleY = scale)
)
