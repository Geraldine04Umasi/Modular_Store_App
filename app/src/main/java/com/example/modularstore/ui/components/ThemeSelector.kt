package com.example.modularstore.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.modularstore.ui.theme.AppThemeMode

@Composable
fun ThemeSelector(
    onThemeSelected: (AppThemeMode) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        AppButton(text = "Blue")   { onThemeSelected(AppThemeMode.BLUE) }
        AppButton(text = "Green")  { onThemeSelected(AppThemeMode.GREEN) }
        AppButton(text = "Purple") { onThemeSelected(AppThemeMode.PURPLE) }
        AppButton(text = "Pink")   { onThemeSelected(AppThemeMode.PINK) }
    }
}