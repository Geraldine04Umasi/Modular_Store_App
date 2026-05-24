package com.example.modularstore.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppToolbar(
    title: String,
    actions: @Composable () -> Unit = {}
) {
    TopAppBar(
        title = { Text(title) },
        actions = { actions() }
    )
}