package com.example.cotizapp.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = lightColorScheme(

    primary = PrimaryColor,

    secondary = SecondaryColor,

    background = BackgroundColor,

    surface = SurfaceColor,

    error = ErrorColor
)

@Composable
fun CotizAppTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(

        colorScheme = AppColorScheme,

        typography = AppTypography,

        content = content
    )
}