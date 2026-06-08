package com.example.modularstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.modularstore.model.Category
import com.example.modularstore.navigation.Routes
import com.example.modularstore.ui.components.AppToolbar
import com.example.modularstore.viewmodel.CategoryUiState
import com.example.modularstore.viewmodel.CategoryViewModel

@Composable
fun CategoryListScreen(
    navController: NavController,
    categoryViewModel: CategoryViewModel
) {
    val uiState by categoryViewModel.uiState.collectAsStateWithLifecycle()

    // Diálogo de confirmación de eliminación
    var categoryToDelete by remember { mutableStateOf<Category?>(null) }

    if (categoryToDelete != null) {
        AlertDialog(
            onDismissRequest = { categoryToDelete = null },
            title            = { Text("Eliminar categoría") },
            text             = { Text("¿Seguro que deseas eliminar \"${categoryToDelete!!.name}\"?") },
            confirmButton    = {
                TextButton(onClick = {
                    categoryViewModel.deleteCategory(categoryToDelete!!.id)
                    categoryToDelete = null
                }) { Text("Eliminar", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton    = {
                TextButton(onClick = { categoryToDelete = null }) { Text("Cancelar") }
            }
        )
    }

    Column {
        AppToolbar(
            title = "Categorías",
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
            },
            actions = {
                IconButton(onClick = { navController.navigate(Routes.ADD_CATEGORY) }) {
                    Icon(Icons.Default.Add, contentDescription = "Agregar categoría")
                }
            }
        )

        when (val s = uiState) {
            is CategoryUiState.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is CategoryUiState.Empty -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text  = "No hay categorías aún.",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                        Spacer(Modifier.height(12.dp))
                        Button(onClick = { navController.navigate(Routes.ADD_CATEGORY) }) {
                            Text("Crear primera categoría")
                        }
                    }
                }
            }

            is CategoryUiState.Error -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(s.message, color = MaterialTheme.colorScheme.error)
                }
            }

            is CategoryUiState.Success -> {
                LazyColumn {
                    items(s.categories, key = { it.id }) { category ->
                        CategoryListItem(
                            category = category,
                            onEdit   = { navController.navigate(Routes.editCategory(category.id)) },
                            onDelete = { categoryToDelete = category }
                        )
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    }
                }
            }
        }
    }
}
@Composable
private fun CategoryListItem(
    category: Category,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    ListItem(
        headlineContent   = {
            Text(category.name, style = MaterialTheme.typography.titleMedium)
        },
        supportingContent = if (category.description.isNotBlank()) {
            { Text(category.description, style = MaterialTheme.typography.bodySmall) }
        } else null,
        trailingContent   = {
            Row {
                IconButton(onClick = onEdit) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Editar",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    )
}