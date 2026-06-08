package com.example.modularstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.modularstore.model.Product
import com.example.modularstore.ui.components.AppToolbar
import com.example.modularstore.ui.components.FormField
import com.example.modularstore.viewmodel.CategoryUiState
import com.example.modularstore.viewmodel.CategoryViewModel
import com.example.modularstore.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditProductScreen(
    productId: Int?,
    productViewModel: ProductViewModel,
    categoryViewModel: CategoryViewModel,
    navController: NavController
) {
    val existingProduct = productId?.let { productViewModel.getProductById(it) }
    val isEditMode = existingProduct != null
    val title = if (isEditMode) "Editar producto" else "Nuevo producto"

    var name        by remember { mutableStateOf(existingProduct?.name        ?: "") }
    var description by remember { mutableStateOf(existingProduct?.description ?: "") }
    var priceText   by remember { mutableStateOf(existingProduct?.price?.toString() ?: "") }
    var imageUrl    by remember { mutableStateOf(existingProduct?.imageUrl    ?: "") }
    var selectedCategory by remember { mutableStateOf(existingProduct?.category ?: "") }

    var nameError     by remember { mutableStateOf(false) }
    var priceError    by remember { mutableStateOf(false) }
    var categoryError by remember { mutableStateOf(false) }

    var dropdownExpanded by remember { mutableStateOf(false) }
    val categoryUiState by categoryViewModel.uiState.collectAsStateWithLifecycle()
    val categoryNames = when (val s = categoryUiState) {
        is CategoryUiState.Success -> s.categories.map { it.name }
        else -> emptyList()
    }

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
            // Nombre
            FormField(
                label       = "Nombre del producto *",
                value       = name,
                onValueChange = {
                    name = it
                    nameError = false
                },
                isError     = nameError,
                errorMessage = "El nombre es obligatorio"
            )

            // Descripción
            FormField(
                label         = "Descripción",
                value         = description,
                onValueChange = { description = it },
                minLines      = 3,
                maxLines      = 5
            )

            // Precio
            FormField(
                label         = "Precio *",
                value         = priceText,
                onValueChange = {
                    priceText = it
                    priceError = false
                },
                isError       = priceError,
                errorMessage  = "Ingresa un precio válido mayor a 0",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                leadingText   = "$"
            )

            // Categoría (dropdown)
            Text(
                text  = "Categoría *",
                style = MaterialTheme.typography.labelLarge,
                color = if (categoryError) MaterialTheme.colorScheme.error
                else MaterialTheme.colorScheme.onSurface
            )
            ExposedDropdownMenuBox(
                expanded         = dropdownExpanded,
                onExpandedChange = { dropdownExpanded = it }
            ) {
                OutlinedTextField(
                    value            = selectedCategory,
                    onValueChange    = {},
                    readOnly         = true,
                    isError          = categoryError,
                    supportingText   = if (categoryError) {
                        { Text("Selecciona una categoría") }
                    } else null,
                    trailingIcon     = { ExposedDropdownMenuDefaults.TrailingIcon(dropdownExpanded) },
                    modifier         = Modifier
                        .fillMaxWidth()
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable),
                    placeholder      = { Text("Seleccionar categoría") }
                )
                ExposedDropdownMenu(
                    expanded         = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false }
                ) {
                    categoryNames.forEach { cat ->
                        DropdownMenuItem(
                            text    = { Text(cat) },
                            onClick = {
                                selectedCategory = cat
                                categoryError    = false
                                dropdownExpanded = false
                            }
                        )
                    }
                }
            }

            // URL de imagen
            FormField(
                label         = "URL de imagen",
                value         = imageUrl,
                onValueChange = { imageUrl = it },
                placeholder   = "https://..."
            )

            Spacer(Modifier.height(8.dp))

            // Botón guardar
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick  = {
                    // Validaciones
                    nameError     = name.isBlank()
                    categoryError = selectedCategory.isBlank()
                    val price     = priceText.toDoubleOrNull()
                    priceError    = price == null || price <= 0

                    if (!nameError && !categoryError && !priceError) {
                        if (isEditMode) {
                            productViewModel.updateProduct(
                                Product(
                                    id          = existingProduct!!.id,
                                    name        = name.trim(),
                                    description = description.trim(),
                                    price       = price!!,
                                    category    = selectedCategory,
                                    imageUrl    = imageUrl.trim()
                                )
                            )
                        } else {
                            productViewModel.addProduct(
                                name        = name,
                                description = description,
                                price       = price!!,
                                category    = selectedCategory,
                                imageUrl    = imageUrl
                            )
                        }
                        navController.popBackStack()
                    }
                }
            ) {
                Text(if (isEditMode) "Guardar cambios" else "Agregar producto")
            }

            // Botón cancelar
            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick  = { navController.popBackStack() }
            ) {
                Text("Cancelar")
            }
        }
    }
}
