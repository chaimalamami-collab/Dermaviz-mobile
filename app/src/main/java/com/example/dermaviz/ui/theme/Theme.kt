package com.example.dermaviz.ui.theme
import com.example.dermaviz.ui.theme.Typography
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val DermavizColorScheme = lightColorScheme(
    primary = BrownPrimary,
    background = BackgroundCream,
    surface = CardWhite,
    onPrimary = CardWhite,
    onBackground = TextDark ,
    secondary = SoftPink
)

@Composable
fun DermavizTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DermavizColorScheme,
        typography = Typography, // <-- ici on utilise la Typography personnalisée
        content = content
    )

}