package com.example.modularstore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.*
import com.example.modularstore.data.CategoryRepositoryImpl
import com.example.modularstore.data.ProductRepositoryImpl
import com.example.modularstore.navigation.AppNavigation
import com.example.modularstore.ui.theme.AppThemeMode
import com.example.modularstore.ui.theme.ModularStoreTheme
import com.example.modularstore.viewmodel.CategoryViewModelFactory
import com.example.modularstore.viewmodel.ProductViewModelFactory
import com.example.modularstore.viewmodel.CategoryViewModel
import com.example.modularstore.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {

    private val productRepository  = ProductRepositoryImpl()
    private val categoryRepository = CategoryRepositoryImpl()
    private val productViewModel: ProductViewModel by viewModels {
        ProductViewModelFactory(productRepository)
    }
    private val categoryViewModel: CategoryViewModel by viewModels {
        CategoryViewModelFactory(categoryRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var currentTheme by remember { mutableStateOf(AppThemeMode.BLUE) }

            ModularStoreTheme(themeMode = currentTheme) {
                AppNavigation(
                    productViewModel  = productViewModel,
                    categoryViewModel = categoryViewModel,
                    onThemeChange     = { name ->
                        currentTheme = when (name) {
                            "GREEN"  -> AppThemeMode.GREEN
                            "PURPLE" -> AppThemeMode.PURPLE
                            "PINK"   -> AppThemeMode.PINK
                            else     -> AppThemeMode.BLUE
                        }
                    }
                )
            }
        }
    }
}