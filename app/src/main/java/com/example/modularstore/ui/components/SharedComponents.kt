package com.example.modularstore.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
@Composable
fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    errorMessage: String = "",
    placeholder: String = "",
    leadingText: String? = null,
    minLines: Int = 1,
    maxLines: Int = 1,
    keyboardOptions: KeyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
) {
    OutlinedTextField(
        value          = value,
        onValueChange  = onValueChange,
        label          = { Text(label) },
        placeholder    = if (placeholder.isNotBlank()) {
            { Text(placeholder, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)) }
        } else null,
        isError        = isError,
        supportingText = if (isError && errorMessage.isNotBlank()) {
            { Text(errorMessage) }
        } else null,
        prefix         = if (leadingText != null) {
            { Text(leadingText) }
        } else null,
        minLines       = minLines,
        maxLines       = maxLines,
        keyboardOptions = keyboardOptions,
        modifier       = modifier.fillMaxWidth()
    )
}

@Composable
fun CategoryFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilterChip(
        selected = selected,
        onClick  = onClick,
        label    = { Text(label) },
        modifier = modifier.padding(horizontal = 4.dp)
    )
}

// Banner de error reutilizable
@Composable
fun ErrorBanner(
    message: String,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        TextButton(
            onClick  = onDismiss,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text  = message,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
        }
    }
}
