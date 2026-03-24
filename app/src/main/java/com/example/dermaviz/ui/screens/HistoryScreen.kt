package com.example.dermaviz.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowForwardIos
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dermaviz.ui.navigation.Screen
import com.example.dermaviz.ui.theme.*

data class AnalysisEntry(val date: String, val score: Int, val type: String, val summary: String)

@Composable
fun HistoryScreen(navController: NavController) {

    val entries = listOf(
        AnalysisEntry("26 Fév 2026", 78, "Peau mixte",   "Légère rougeur, points noirs"),
        AnalysisEntry("18 Fév 2026", 71, "Peau mixte",   "Déshydratation modérée"),
        AnalysisEntry("05 Fév 2026", 65, "Peau grasse",  "Acné légère, excès de sébum"),
        AnalysisEntry("22 Jan 2026", 82, "Peau normale", "Bonne hydratation"),
        AnalysisEntry("10 Jan 2026", 74, "Peau mixte",   "Pores dilatés zone T")
    )

    Scaffold(
        containerColor = BackgroundCream,
        bottomBar      = { DermavizBottomBar(navController) }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(colors = listOf(GradientTop, GradientCenter)),
                        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 28.dp)
            ) {
                Column {
                    Text("Historique", style = MaterialTheme.typography.titleLarge.copy(fontSize = 24.sp), color = BackgroundCream)
                    Spacer(Modifier.height(4.dp))
                    Text("${entries.size} analyses effectuées", style = MaterialTheme.typography.bodySmall, color = BackgroundCream.copy(alpha = 0.6f))
                }
            }

            Spacer(Modifier.height(16.dp))

            LazyColumn(
                contentPadding      = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(entries) { entry ->
                    HistoryCard(entry = entry, onClick = { navController.navigate(Screen.Result.route) })
                }
            }
        }
    }
}

@Composable
private fun HistoryCard(entry: AnalysisEntry, onClick: () -> Unit) {
    Row(
        modifier          = Modifier
            .fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(CardWhite)
            .clickable(onClick = onClick).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier         = Modifier.size(52.dp).clip(RoundedCornerShape(14.dp))
                .background(if (entry.score >= 75) SoftPink.copy(alpha = 0.2f) else BrownPrimary.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Text("${entry.score}", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold, fontSize = 18.sp), color = if (entry.score >= 75) SoftPink else BrownPrimary)
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(entry.date,    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = BrownDark)
            Text(entry.type,    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),  color = BrownPrimary)
            Text(entry.summary, style = MaterialTheme.typography.bodySmall,                                       color = TextDark.copy(alpha = 0.55f))
        }
        Icon(Icons.Outlined.ArrowForwardIos, null, tint = BrownPrimary.copy(alpha = 0.35f), modifier = Modifier.size(16.dp))
    }
}