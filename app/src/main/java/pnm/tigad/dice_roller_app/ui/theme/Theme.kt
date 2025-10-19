package pnm.tigad.diceroller.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 🎨 Definisi warna maroon
val Maroon = Color(0xFF800000)
val MaroonDark = Color(0xFF4B0000)
val MaroonLight = Color(0xFFB04A4A)
val White = Color(0xFFFFFFFF)

private val DarkColorScheme = darkColorScheme(
    primary = MaroonLight,
    onPrimary = White,
    secondary = MaroonDark,
    background = Color(0xFF121212),
    onBackground = White
)

private val LightColorScheme = lightColorScheme(
    primary = Maroon,
    onPrimary = White,
    secondary = MaroonLight,
    background = Color(0xFFFFEBEE), // lembut, hampir pink muda
    onBackground = Color.Black
)

@Composable
fun DiceRollerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}