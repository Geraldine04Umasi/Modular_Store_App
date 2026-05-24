package com.example.modularstore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.modularstore.model.Product
import com.example.modularstore.model.sampleProducts
import com.example.modularstore.navigation.AppNavigation
import com.example.modularstore.ui.theme.AppThemeMode
import com.example.modularstore.ui.theme.ModularStoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var currentTheme by remember { mutableStateOf(AppThemeMode.BLUE) }
            var favorites by remember { mutableStateOf(listOf<Product>()) }
            var cart by remember { mutableStateOf(listOf<Product>()) }

            ModularStoreTheme(themeMode = currentTheme) {
                AppNavigation(
                    products = sampleProducts,
                    favorites = favorites,
                    cart = cart,
                    onThemeChange = {
                        currentTheme = when (it) {
                            "GREEN"  -> AppThemeMode.GREEN
                            "PURPLE" -> AppThemeMode.PURPLE
                            "PINK"   -> AppThemeMode.PINK
                            else     -> AppThemeMode.BLUE
                        }
                    },
                    onToggleFavorite = { product ->
                        favorites = if (favorites.any { it.id == product.id })
                            favorites.filter { it.id != product.id }
                        else
                            favorites + product
                    },
                    onAddToCart = { product ->
                        cart = cart + product
                    },
                    onRemoveFromCart = { product ->
                        cart = cart - product
                    }
                )
            }
        }
    }
}