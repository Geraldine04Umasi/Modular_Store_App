package com.example.modularstore.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

enum class AppThemeMode {
    BLUE, GREEN, PURPLE, PINK
}

@Composable
fun ModularStoreTheme(
    themeMode: AppThemeMode,
    content: @Composable () -> Unit
) {
    val colorScheme = when (themeMode) {
        AppThemeMode.BLUE -> lightColorScheme(
            primary = BluePrimary,
            onPrimary = BlueOnPrimary,
            background = BlueBackground,
            surface = BlueBackground
        )
        AppThemeMode.GREEN -> lightColorScheme(
            primary = GreenPrimary,
            onPrimary = GreenOnPrimary,
            background = GreenBackground,
            surface = GreenBackground
        )
        AppThemeMode.PURPLE -> lightColorScheme(
            primary = PurplePrimary,
            onPrimary = PurpleOnPrimary,
            background = PurpleBackground,
            surface = PurpleBackground
        )
        AppThemeMode.PINK -> lightColorScheme(
            primary = PinkPrimary,
            onPrimary = PinkOnPrimary,
            background = PinkBackground,
            surface = PinkBackground
        )
    }

    val typography = when (themeMode) {
        AppThemeMode.PINK -> PinkTypography
        else -> DefaultTypography
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        content = content
    )
}