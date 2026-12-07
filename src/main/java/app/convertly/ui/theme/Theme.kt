
package app.convertly.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = ConvertlyPrimary,
    onPrimary = ConvertlyOnPrimary,
    primaryContainer = ConvertlyPrimaryContainer,
    onPrimaryContainer = ConvertlyOnPrimaryContainer,
    background = ConvertlyBackground,
    onBackground = ConvertlyOnBackground,
    surface = ConvertlySurface,
    onSurface = ConvertlyOnSurface,
    surfaceVariant = ConvertlySurfaceVariant,
    onSurfaceVariant = ConvertlyOnSurfaceVariant,
    outline = ConvertlyOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = ConvertlyDarkPrimary,
    onPrimary = ConvertlyDarkOnPrimary,
    primaryContainer = ConvertlyDarkPrimaryContainer,
    onPrimaryContainer = ConvertlyDarkOnPrimaryContainer,
    background = ConvertlyDarkBackground,
    onBackground = ConvertlyDarkOnBackground,
    surface = ConvertlyDarkSurface,
    onSurface = ConvertlyDarkOnSurface,
    surfaceVariant = ConvertlyDarkSurfaceVariant,
    onSurfaceVariant = ConvertlyDarkOnSurfaceVariant,
    outline = ConvertlyDarkOutline
)

@Composable
fun ConvertlyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
