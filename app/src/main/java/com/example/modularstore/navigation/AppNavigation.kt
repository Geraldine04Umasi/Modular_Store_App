package com.example.modularstore.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.modularstore.model.Product
import com.example.modularstore.ui.screens.*

@Composable
fun AppNavigation(
    products: List<Product>,
    favorites: List<Product>,
    cart: List<Product>,
    onThemeChange: (String) -> Unit,
    onToggleFavorite: (Product) -> Unit,
    onAddToCart: (Product) -> Unit,
    onRemoveFromCart: (Product) -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                navController = navController,
                onThemeChange = onThemeChange,
                favorites = favorites,
                cart = cart,
                onToggleFavorite = onToggleFavorite,
                onAddToCart = onAddToCart,
                products = products
            )
        }
        composable("detail/{productId}") { backStack ->
            val productId = backStack.arguments?.getString("productId")?.toIntOrNull()
            val product = products.find { it.id == productId }
            product?.let {
                DetailScreen(
                    product = it,
                    isFavorite = favorites.any { fav -> fav.id == it.id },
                    onToggleFavorite = onToggleFavorite,
                    onAddToCart = onAddToCart
                )
            }
        }
        composable("favorites") {
            FavoritesScreen(
                navController = navController,
                favorites = favorites,
                onToggleFavorite = onToggleFavorite,
                onAddToCart = onAddToCart
            )
        }
        composable("cart") {
            CartScreen(
                cart = cart,
                onRemoveFromCart = onRemoveFromCart
            )
        }
    }
}