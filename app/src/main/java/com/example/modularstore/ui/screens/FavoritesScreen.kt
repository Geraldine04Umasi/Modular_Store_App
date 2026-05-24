package com.example.modularstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.modularstore.model.Product
import com.example.modularstore.ui.components.AppToolbar
import com.example.modularstore.ui.components.ProductCard

@Composable
fun FavoritesScreen(
    navController: NavController,
    favorites: List<Product>,
    onToggleFavorite: (Product) -> Unit,
    onAddToCart: (Product) -> Unit
) {
    Column {
        AppToolbar(title = "Favoritos")

        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No tienes favoritos aún.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            }
        } else {
            LazyColumn {
                items(favorites) { product ->
                    ProductCard(
                        product = product,
                        isFavorite = true,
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

