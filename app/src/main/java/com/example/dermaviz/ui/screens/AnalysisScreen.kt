package com.example.dermaviz.ui.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.dermaviz.ui.navigation.Screen
import com.example.dermaviz.ui.theme.*
import java.io.File

@Composable
fun AnalysisScreen(navController: NavController) {

    val context = LocalContext.current
    
    // On garde l'état de l'image sélectionnée
    var selectedImage by remember { mutableStateOf<Uri?>(null) }
    val scrollState = rememberScrollState()

    // 📁 Launcher Galerie
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        selectedImage = uri
    }

    // 📷 Configuration Camera
    val photoFile = File(context.cacheDir, "temp_photo.jpg")
    val photoUri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.provider",
        photoFile
    )

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            selectedImage = photoUri
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            cameraLauncher.launch(photoUri)
        } else {
            Toast.makeText(context, "Permission caméra refusée", Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        containerColor = BackgroundCream,
        bottomBar = { DermavizBottomBar(navController) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            // Top Navigation Bar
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
                    text = "Analyse IA",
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
                
                // Zone de prévisualisation de l'image (Design Pro)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .clip(RoundedCornerShape(32.dp))
                        .background(Color.White)
                        .dashedBorder(
                            color = if (selectedImage == null) BrownPrimary.copy(alpha = 0.3f) else Color.Transparent,
                            cornerRadius = 32.dp,
                            strokeWidth = 2.dp,
                            dashLength = 15f,
                            gapLength = 10f
                        )
                        .clickable { galleryLauncher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    if (selectedImage != null) {
                        AsyncImage(
                            model = selectedImage,
                            contentDescription = "Photo de peau",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        // Badge de succès
                        Box(
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            contentAlignment = Alignment.TopEnd
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = BrownPrimary, modifier = Modifier.size(32.dp))
                        }
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Default.AddPhotoAlternate, 
                                contentDescription = null, 
                                tint = BrownPrimary.copy(alpha = 0.4f),
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(Modifier.height(16.dp))
                            Text(
                                "Cliquez pour ajouter une photo",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextDark.copy(alpha = 0.5f)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(32.dp))

                // Instructions professionnelles
                Card(
                    colors = CardDefaults.cardColors(containerColor = BrownPrimary.copy(alpha = 0.05f)),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.Info, contentDescription = null, tint = BrownPrimary)
                        Spacer(Modifier.width(12.dp))
                        Text(
                            "Pour un meilleur résultat, assurez-vous d'avoir un bon éclairage naturel.",
                            style = MaterialTheme.typography.bodySmall,
                            color = BrownPrimary
                        )
                    }
                }

                Spacer(Modifier.height(32.dp))

                // Boutons d'action
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    
                    // Capturer Photo
                    Button(
                        onClick = {
                            if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                                cameraLauncher.launch(photoUri)
                            } else {
                                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BrownPrimary)
                    ) {
                        Icon(Icons.Default.CameraAlt, contentDescription = null)
                        Spacer(Modifier.width(12.dp))
                        Text("Prendre une photo", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                    }

                    // Importer Galerie
                    OutlinedButton(
                        onClick = { galleryLauncher.launch("image/*") },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = BrownPrimary)
                    ) {
                        Text("Importer depuis la galerie", style = MaterialTheme.typography.bodyLarge)
                    }
                }

                // --- MODIFICATION ICI : Navigation vers le questionnaire ---
                if (selectedImage != null) {
                    Spacer(Modifier.height(32.dp))
                    Button(
                        onClick = { 
                            navController.navigate(Screen.Questionnaire.route)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SoftPink)
                    ) {
                        Text(
                            "LANCER L'ANALYSE EXPERTE",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold, 
                                letterSpacing = 1.sp
                            ),
                            color = CardWhite
                        )
                    }
                }

                Spacer(Modifier.height(40.dp))
            }
        }
    }
}

fun Modifier.dashedBorder(
    color: Color,
    cornerRadius: Dp,
    strokeWidth: Dp,
    dashLength: Float,
    gapLength: Float
): Modifier = this.drawBehind {
    drawRoundRect(
        color = color,
        style = Stroke(
            width = strokeWidth.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(dashLength, gapLength),
                0f
            )
        ),
        cornerRadius = CornerRadius(cornerRadius.toPx())
    )
}
