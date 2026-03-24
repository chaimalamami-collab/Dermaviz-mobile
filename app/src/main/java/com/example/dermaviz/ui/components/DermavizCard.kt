package com.example.dermaviz.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import com.example.dermaviz.ui.theme.CardWhite

@Composable
fun DermavizCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),   // Coins arrondis premium
        elevation = CardDefaults.cardElevation(10.dp),  // Ombre douce
        colors = CardDefaults.cardColors(
            containerColor = CardWhite       // Couleur blanche
        )
    ) {
        Box(
            modifier = Modifier.padding(16.dp)  // Espace intérieur
        ) {
            content()
        }
    }
}