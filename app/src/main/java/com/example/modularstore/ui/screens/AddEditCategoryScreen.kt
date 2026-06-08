package com.example.modularstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.modularstore.model.Category
import com.example.modularstore.ui.components.AppToolbar
import com.example.modularstore.ui.components.FormField
import com.example.modularstore.viewmodel.CategoryUiState
import com.example.modularstore.viewmodel.CategoryViewModel

@Composable
fun AddEditCategoryScreen(
    categoryId: Int?,
    categoryViewModel: CategoryViewModel,
    navController: NavController
) {
    val existingCategory = categoryId?.let { id ->
        val state = categoryViewModel.uiState.value
        if (state is CategoryUiState.Success) state.categories.find { it.id == id } else null
    }
    val isEditMode = existingCategory != null
    val title = if (isEditMode) "Editar categoría" else "Nueva categoría"

    var name        by remember { mutableStateOf(existingCategory?.name        ?: "") }
    var description by remember { mutableStateOf(existingCategory?.description ?: "") }
    var nameError   by remember { mutableStateOf(false) }

    Column {
        AppToolbar(
            title = title,
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
            }
        )

        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FormField(
                label         = "Nombre de la categoría *",
                value         = name,
                onValueChange = {
                    name = it
                    nameError = false
                },
                isError       = nameError,
                errorMessage  = "El nombre es obligatorio"
            )

            FormField(
                label         = "Descripción",
                value         = description,
                onValueChange = { description = it },
                minLines      = 2,
                maxLines      = 4
            )

            Spacer(Modifier.height(8.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick  = {
                    nameError = name.isBlank()
                    if (!nameError) {
                        if (isEditMode) {
                            categoryViewModel.updateCategory(
                                Category(
                                    id          = existingCategory!!.id,
                                    name        = name.trim(),
                                    description = description.trim()
                                )
                            )
                        } else {
                            categoryViewModel.addCategory(
                                name        = name,
                                description = description
                            )
                        }
                        navController.popBackStack()
                    }
                }
            ) {
                Text(if (isEditMode) "Guardar cambios" else "Crear categoría")
            }

            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick  = { navController.popBackStack() }
            ) {
                Text("Cancelar")
            }
        }
    }
}