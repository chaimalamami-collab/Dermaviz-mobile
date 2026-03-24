package com.example.dermaviz.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dermaviz.ui.navigation.Screen
import com.example.dermaviz.ui.theme.*

// ── Composant : Dropdown réutilisable ────────────────────────────────────────
@Composable
private fun StyledDropdown(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = buildAnnotatedString {
                append(label)
                withStyle(SpanStyle(color = BrownPrimary)) { append(" *") }
            },
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = TextDark,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        Box {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = if (expanded) 2.dp else 1.dp,
                        color = if (expanded) BrownPrimary else BrownPrimary.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
                    .clickable { expanded = true }
                    .padding(horizontal = 14.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selected.ifEmpty { "Sélectionner" },
                    fontSize = 14.sp,
                    color = if (selected.isEmpty()) TextDark.copy(alpha = 0.4f) else TextDark
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = BrownPrimary
                )
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .background(Color.White)
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = option,
                                fontSize = 14.sp,
                                color = if (option == selected) BrownPrimary else TextDark,
                                fontWeight = if (option == selected) FontWeight.SemiBold else FontWeight.Normal
                            )
                        },
                        onClick = { onSelect(option); expanded = false }
                    )
                }
            }
        }
    }
}

// ── Composant : Titre de section ─────────────────────────────────────────────
@Composable
private fun SectionHeader(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = title.uppercase(),
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = BrownPrimary,
            letterSpacing = 1.2.sp
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            color = BrownPrimary.copy(alpha = 0.1f),
            thickness = 1.dp
        )
    }
}

// ── Composant : Choix radio horizontal ──────────────────────────────────────
@Composable
private fun RadioRow(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = buildAnnotatedString {
                append(label)
                withStyle(SpanStyle(color = BrownPrimary)) { append(" *") }
            },
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = TextDark,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
            options.forEach { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { onSelect(option) }
                ) {
                    RadioButton(
                        selected = selected == option,
                        onClick = { onSelect(option) },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = BrownPrimary,
                            unselectedColor = BrownPrimary.copy(alpha = 0.3f)
                        )
                    )
                    Text(
                        text = option,
                        fontSize = 14.sp,
                        color = TextDark,
                        modifier = Modifier.padding(start = 2.dp)
                    )
                }
            }
        }
    }
}

// ── Composant : Tag ingrédient ───────────────────────────────────────────────
@Composable
private fun IngredientTag(label: String, onRemove: (() -> Unit)? = null, onClick: (() -> Unit)? = null) {
    Row(
        modifier = Modifier
            .border(1.dp, BrownPrimary.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(if (onRemove == null) Color.Transparent else BrownPrimary.copy(alpha = 0.05f))
            .clickable(enabled = onClick != null) { onClick?.invoke() }
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        if (onRemove == null) {
            Text(text = "+ $label", fontSize = 13.sp, color = BrownPrimary)
        } else {
            Text(text = label, fontSize = 13.sp, color = BrownPrimary, fontWeight = FontWeight.Medium)
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Supprimer",
                tint = BrownPrimary,
                modifier = Modifier
                    .size(14.dp)
                    .clickable { onRemove() }
            )
        }
    }
}

// ── Composant : Wrap Row ──────────────────────────────────────────────────
@Composable
private fun WrapRow(
    modifier: Modifier = Modifier,
    spacing: Int = 8,
    content: @Composable () -> Unit
) {
    androidx.compose.ui.layout.Layout(
        modifier = modifier,
        content = content
    ) { measurables, constraints ->
        val spacingPx = spacing.dp.roundToPx()
        val rows = mutableListOf<List<androidx.compose.ui.layout.Placeable>>()
        var currentRow = mutableListOf<androidx.compose.ui.layout.Placeable>()
        var currentRowWidth = 0

        measurables.forEach { measurable ->
            val placeable = measurable.measure(constraints.copy(minWidth = 0))
            if (currentRowWidth + placeable.width > constraints.maxWidth && currentRow.isNotEmpty()) {
                rows.add(currentRow)
                currentRow = mutableListOf()
                currentRowWidth = 0
            }
            currentRow.add(placeable)
            currentRowWidth += placeable.width + spacingPx
        }
        if (currentRow.isNotEmpty()) rows.add(currentRow)

        val totalHeight = if (rows.isEmpty()) 0 else rows.sumOf { row -> row.maxOf { it.height } + spacingPx }

        layout(constraints.maxWidth, totalHeight) {
            var y = 0
            rows.forEach { row ->
                var x = 0
                val rowHeight = row.maxOf { it.height }
                row.forEach { placeable ->
                    placeable.placeRelative(x, y)
                    x += placeable.width + spacingPx
                }
                y += rowHeight + spacingPx
            }
        }
    }
}

// ── Écran principal ──────────────────────────────────────────────────────────
@Composable
fun SkinProfileQuestionnaireScreen(navController: NavController) {

    val scrollState = rememberScrollState()

    // États du formulaire
    var trancheAge by remember { mutableStateOf("") }
    var sexe by remember { mutableStateOf("") }
    var phototype by remember { mutableStateOf("") }
    var typePeau by remember { mutableStateOf("") }
    var climat by remember { mutableStateOf("") }
    var expositionSoleil by remember { mutableStateOf("") }
    var niveauStress by remember { mutableStateOf("") }
    var sensibiliteExt by remember { mutableStateOf("") }
    var ingredientInput by remember { mutableStateOf("") }
    var allergies by remember { mutableStateOf(listOf<String>()) }

    val suggestionsRapides = listOf(
        "Alcool", "Parfums", "Rétinoïdes", "Vitamine C", "Sulfates", "Parabènes"
    )

    Scaffold(
        containerColor = BackgroundCream,
        topBar = {
            // Header professionnel Vert Sauge
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .background(
                        brush = Brush.verticalGradient(colors = listOf(GradientTop, GradientCenter)),
                        shape = RoundedCornerShape(bottomStart = 48.dp, bottomEnd = 48.dp)
                    )
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier.align(Alignment.Start).background(Color.White.copy(alpha = 0.2f), CircleShape)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = CardWhite)
                    }
                    Text(
                        text  = "Votre Profil",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Light, letterSpacing = 2.sp),
                        color = CardWhite
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text  = "PERSONNALISEZ VOTRE ANALYSE IA",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, letterSpacing = 3.sp),
                        color = CardWhite.copy(alpha = 0.7f)
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = paddingValues.calculateTopPadding() - 20.dp) // Pour chevaucher un peu le header
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp)
        ) {
            // Carte principale du formulaire
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    
                    SectionHeader("Données Personnelles")
                    StyledDropdown("Tranche d'âge", listOf("18-25", "26-35", "36-45", "46+"), trancheAge) { trancheAge = it }
                    StyledDropdown("Sexe", listOf("Homme", "Femme", "Autre"), sexe) { sexe = it }

                    SectionHeader("Votre Peau")
                    StyledDropdown("Phototype", listOf("I", "II", "III", "IV", "V", "VI"), phototype) { phototype = it }
                    StyledDropdown("Type de peau", listOf("Sèche", "Grasse", "Mixte", "Normale"), typePeau) { typePeau = it }

                    SectionHeader("Environnement")
                    StyledDropdown("Climat", listOf("Chaud", "Froid", "Humide", "Sec"), climat) { climat = it }
                    RadioRow("Niveau de Stress", listOf("Faible", "Modéré", "Élevé"), niveauStress) { niveauStress = it }

                    SectionHeader("Allergies Connues")
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BrownPrimary.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            if (allergies.isEmpty()) {
                                Text("Aucun ingrédient ajouté", color = TextDark.copy(alpha = 0.4f), fontSize = 14.sp)
                            } else {
                                WrapRow(spacing = 8) {
                                    allergies.forEach { ing ->
                                        IngredientTag(label = ing, onRemove = { allergies = allergies - ing })
                                    }
                                }
                            }
                        }
                        
                        Text("Suggestions rapides :", style = MaterialTheme.typography.bodySmall, color = BrownPrimary)
                        WrapRow(spacing = 8) {
                            suggestionsRapides.forEach { suggestion ->
                                if (!allergies.contains(suggestion)) {
                                    IngredientTag(label = suggestion, onClick = { allergies = allergies + suggestion })
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    // Bouton Final
                    Button(
                        onClick = { 
                            navController.navigate(Screen.Result.route) {
                                popUpTo(Screen.Analysis.route) { inclusive = true }
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SoftPink)
                    ) {
                        Text("VOIR LES RÉSULTATS", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = CardWhite)
                    }
                }
            }
            Spacer(Modifier.height(40.dp))
        }
    }
}
