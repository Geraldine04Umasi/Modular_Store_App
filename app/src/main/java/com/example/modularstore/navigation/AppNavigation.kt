package com.example.modularstore.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.modularstore.ui.screens.*
import com.example.modularstore.viewmodel.CategoryViewModel
import com.example.modularstore.viewmodel.ProductViewModel
object Routes {
    const val HOME            = "home"
    const val DETAIL          = "detail/{productId}"
    const val FAVORITES       = "favorites"
    const val CART            = "cart"
    const val ADD_PRODUCT     = "add_product"
    const val EDIT_PRODUCT    = "edit_product/{productId}"
    const val CATEGORIES      = "categories"
    const val ADD_CATEGORY    = "add_category"
    const val EDIT_CATEGORY   = "edit_category/{categoryId}"

    fun detail(id: Int)       = "detail/$id"
    fun editProduct(id: Int)  = "edit_product/$id"
    fun editCategory(id: Int) = "edit_category/$id"
}

@Composable
fun AppNavigation(
    productViewModel: ProductViewModel,
    categoryViewModel: CategoryViewModel,
    onThemeChange: (String) -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                navController      = navController,
                productViewModel   = productViewModel,
                onThemeChange      = onThemeChange
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStack ->
            val productId = backStack.arguments?.getInt("productId") ?: return@composable
            DetailScreen(
                productId        = productId,
                productViewModel = productViewModel,
                navController    = navController
            )
        }

        // Favoritos
        composable(Routes.FAVORITES) {
            FavoritesScreen(
                navController    = navController,
                productViewModel = productViewModel
            )
        }

        composable(Routes.CART) {
            CartScreen(
                navController    = navController,
                productViewModel = productViewModel
            )
        }

        composable(Routes.ADD_PRODUCT) {
            AddEditProductScreen(
                productId        = null,
                productViewModel = productViewModel,
                categoryViewModel = categoryViewModel,
                navController    = navController
            )
        }

        composable(
            route = Routes.EDIT_PRODUCT,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStack ->
            val productId = backStack.arguments?.getInt("productId")
            AddEditProductScreen(
                productId        = productId,
                productViewModel = productViewModel,
                categoryViewModel = categoryViewModel,
                navController    = navController
            )
        }

        composable(Routes.CATEGORIES) {
            CategoryListScreen(
                navController       = navController,
                categoryViewModel   = categoryViewModel
            )
        }

        composable(Routes.ADD_CATEGORY) {
            AddEditCategoryScreen(
                categoryId        = null,
                categoryViewModel = categoryViewModel,
                navController     = navController
            )
        }

        composable(
            route = Routes.EDIT_CATEGORY,
            arguments = listOf(navArgument("categoryId") { type = NavType.IntType })
        ) { backStack ->
            val categoryId = backStack.arguments?.getInt("categoryId")
            AddEditCategoryScreen(
                categoryId        = categoryId,
                categoryViewModel = categoryViewModel,
                navController     = navController
            )
        }
    }
}