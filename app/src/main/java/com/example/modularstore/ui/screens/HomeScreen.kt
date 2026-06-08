package com.example.modularstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.modularstore.navigation.Routes
import com.example.modularstore.ui.components.*
import com.example.modularstore.viewmodel.ProductUiState
import com.example.modularstore.viewmodel.ProductViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    productViewModel: ProductViewModel,
    onThemeChange: (String) -> Unit
) {
    val uiState     by productViewModel.uiState.collectAsStateWithLifecycle()
    val searchQuery by productViewModel.searchQuery.collectAsStateWithLifecycle()
    val favorites   by productViewModel.favorites.collectAsStateWithLifecycle()
    val cart        by productViewModel.cart.collectAsStateWithLifecycle()

    val categories = when (val s = uiState) {
        is ProductUiState.Success -> s.products.map { it.category }.distinct()
        else -> emptyList()
    }

    Column {
        AppToolbar(
            title = "Modular Store",
            actions = {
                IconButton(onClick = { navController.navigate(Routes.CATEGORIES) }) {
                    Icon(Icons.Default.List, contentDescription = "Categorías")
                }
                IconButton(onClick = { navController.navigate(Routes.FAVORITES) }) {
                    BadgedBox(badge = {
                        if (favorites.isNotEmpty()) Badge { Text("${favorites.size}") }
                    }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favoritos")
                    }
                }
                IconButton(onClick = { navController.navigate(Routes.CART) }) {
                    BadgedBox(badge = {
                        if (cart.isNotEmpty()) Badge { Text("${cart.size}") }
                    }) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = "Carrito")
                    }
                }
            }
        )

        LazyColumn {
            item {
                ThemeSelector { onThemeChange(it.name) }
            }

            item {
                SearchBar(
                    query         = searchQuery,
                    onQueryChange = { productViewModel.search(it) }
                )
            }

            if (categories.isNotEmpty()) {
                item {
                    Text(
                        text     = "Categorías",
                        style    = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    LazyRow(contentPadding = PaddingValues(horizontal = 12.dp)) {
                        items(categories, key = { it }) { category ->
                            CategoryFilterChip(
                                label    = category,
                                selected = searchQuery == category,
                                onClick  = {
                                    if (searchQuery == category) productViewModel.clearSearch()
                                    else productViewModel.filterByCategory(category)
                                }
                            )
                        }
                    }
                }
            }

            item {
                Row(
                    modifier              = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Text(
                        text  = if (searchQuery.isBlank()) "Todos los productos"
                        else "Resultados: \"$searchQuery\"",
                        style = MaterialTheme.typography.titleMedium
                    )
                    FilledTonalIconButton(
                        onClick = { navController.navigate(Routes.ADD_PRODUCT) }
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Agregar producto")
                    }
                }
            }

            when (val s = uiState) {
                is ProductUiState.Loading -> item {
                    Box(
                        modifier          = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment  = Alignment.Center
                    ) { CircularProgressIndicator() }
                }

                is ProductUiState.Success -> items(s.products, key = { it.id }) { product ->
                    ProductCard(
                        product         = product,
                        isFavorite      = favorites.any { it.id == product.id },
                        onViewDetail    = { navController.navigate(Routes.detail(it.id)) },
                        onToggleFavorite = { productViewModel.toggleFavorite(it) },
                        onAddToCart     = { productViewModel.addToCart(it) },
                        onEdit          = { navController.navigate(Routes.editProduct(it.id)) },
                        onDelete        = { productViewModel.deleteProduct(it.id) }
                    )
                }

                is ProductUiState.Empty -> item {
                    Box(
                        modifier         = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text  = "No se encontraron productos.",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                    }
                }

                is ProductUiState.Error -> item {
                    ErrorBanner(
                        message = s.message,
                        onDismiss = { productViewModel.clearError() }
                    )
                }
            }
        }
    }
}
