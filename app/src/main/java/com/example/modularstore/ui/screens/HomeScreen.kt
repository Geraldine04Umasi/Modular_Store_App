package com.example.modularstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.modularstore.model.Product
import com.example.modularstore.ui.components.*

@Composable
fun HomeScreen(
    navController: NavController,
    onThemeChange: (String) -> Unit,
    favorites: List<Product>,
    cart: List<Product>,
    onToggleFavorite: (Product) -> Unit,
    onAddToCart: (Product) -> Unit,
    products: List<Product>
) {
    var searchQuery by remember { mutableStateOf("") }

    val categories = products.map { it.category }.distinct()

    val filteredProducts = remember(searchQuery, products) {
        if (searchQuery.isBlank()) products
        else products.filter {
            it.name.contains(searchQuery, ignoreCase = true) ||
                    it.category.contains(searchQuery, ignoreCase = true) ||
                    it.description.contains(searchQuery, ignoreCase = true)
        }
    }

    Column {
        AppToolbar(
            title = "Modular Store",
            actions = {
                IconButton(onClick = { navController.navigate("favorites") }) {
                    BadgedBox(
                        badge = {
                            if (favorites.isNotEmpty())
                                Badge { Text("${favorites.size}") }
                        }
                    ) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favoritos")
                    }
                }
                IconButton(onClick = { navController.navigate("cart") }) {
                    BadgedBox(
                        badge = {
                            if (cart.isNotEmpty())
                                Badge { Text("${cart.size}") }
                        }
                    ) {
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
                    query = searchQuery,
                    onQueryChange = { searchQuery = it }
                )
            }
            item {
                Text(
                    text = "Categorías",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 12.dp)
                ) {
                    items(categories) { category ->
                        val count = products.count { it.category == category }
                        CategoryCard(
                            categoryName = category,
                            productCount = count,
                            onCategoryClick = { searchQuery = category }
                        )
                    }
                }
            }
            item {
                Text(
                    text = if (searchQuery.isBlank()) "Todos los productos"
                    else "Resultados para \"$searchQuery\"",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
            if (filteredProducts.isEmpty()) {
                item {
                    Text(
                        text = "No se encontraron productos.",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                }
            } else {
                items(filteredProducts) { product ->
                    ProductCard(
                        product = product,
                        isFavorite = favorites.any { it.id == product.id },
                        onViewDetail = {
                            navController.navigate("detail/${it.id}")
                        },
                        onToggleFavorite = onToggleFavorite,
                        onAddToCart = onAddToCart
                    )
                }
            }
        }
    }
}