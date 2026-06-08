package com.example.modularstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.modularstore.navigation.Routes
import com.example.modularstore.ui.components.AppToolbar
import com.example.modularstore.ui.components.ProductCard
import com.example.modularstore.viewmodel.ProductViewModel

@Composable
fun FavoritesScreen(
    navController: NavController,
    productViewModel: ProductViewModel
) {
    val favorites by productViewModel.favorites.collectAsStateWithLifecycle()

    Column {
        AppToolbar(
            title = "Favoritos",
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
            }
        )

        if (favorites.isEmpty()) {
            Box(
                modifier         = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text  = "No tienes favoritos aún.",
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            }
        } else {
            LazyColumn {
                items(favorites, key = { it.id }) { product ->
                    ProductCard(
                        product          = product,
                        isFavorite       = true,
                        onViewDetail     = { navController.navigate(Routes.detail(it.id)) },
                        onToggleFavorite = { productViewModel.toggleFavorite(it) },
                        onAddToCart      = { productViewModel.addToCart(it) },
                        onEdit           = { navController.navigate(Routes.editProduct(it.id)) },
                        onDelete         = { productViewModel.deleteProduct(it.id) }
                    )
                }
            }
        }
    }
}

