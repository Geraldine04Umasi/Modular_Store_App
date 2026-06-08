package com.example.modularstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.modularstore.navigation.Routes
import com.example.modularstore.ui.components.AppButton
import com.example.modularstore.ui.components.AppToolbar
import com.example.modularstore.viewmodel.ProductViewModel

@Composable
fun DetailScreen(
    productId: Int,
    productViewModel: ProductViewModel,
    navController: NavController
) {
    val favorites by productViewModel.favorites.collectAsStateWithLifecycle()
    val product = productViewModel.getProductById(productId)

    if (product == null) {
        LaunchedEffect(Unit) { navController.popBackStack() }
        return
    }

    val isFavorite = favorites.any { it.id == product.id }

    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        AppToolbar(
            title = "Detalle",
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
            },
            actions = {
                IconButton(onClick = { navController.navigate(Routes.editProduct(product.id)) }) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar")
                }
            }
        )

        AsyncImage(
            model            = product.imageUrl,
            contentDescription = product.name,
            modifier         = Modifier
                .fillMaxWidth()
                .height(220.dp),
            contentScale     = ContentScale.Crop
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text     = product.name,
                    style    = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { productViewModel.toggleFavorite(product) }) {
                    Icon(
                        imageVector      = if (isFavorite) Icons.Default.Favorite
                        else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorito",
                        tint             = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(Modifier.height(4.dp))
            AssistChip(
                onClick  = {},
                label    = { Text(product.category) }
            )
            Spacer(Modifier.height(12.dp))
            Text("Descripción", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(product.description, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(16.dp))
            Text(
                text  = "$${String.format("%.2f", product.price)}",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(20.dp))
            AppButton(
                text     = "Agregar al carrito",
                modifier = Modifier.fillMaxWidth(),
                onClick  = { productViewModel.addToCart(product) }
            )
        }
    }
}