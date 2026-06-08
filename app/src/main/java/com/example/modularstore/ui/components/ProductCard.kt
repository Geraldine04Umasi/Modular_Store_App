package com.example.modularstore.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.modularstore.model.Product
@Composable
fun ProductCard(
    product: Product,
    isFavorite: Boolean = false,
    onViewDetail: (Product) -> Unit,
    onToggleFavorite: (Product) -> Unit = {},
    onAddToCart: (Product) -> Unit = {},
    onEdit: (Product) -> Unit = {},
    onDelete: (Product) -> Unit = {}
) {

    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title            = { Text("Eliminar producto") },
            text             = { Text("¿Seguro que deseas eliminar \"${product.name}\"?") },
            confirmButton    = {
                TextButton(onClick = {
                    onDelete(product)
                    showDeleteDialog = false
                }) { Text("Eliminar", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton    = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancelar") }
            }
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        AsyncImage(
            model              = product.imageUrl,
            contentDescription = product.name,
            modifier           = Modifier
                .fillMaxWidth()
                .height(150.dp),
            contentScale       = ContentScale.Crop
        )

        Column(modifier = Modifier.padding(16.dp)) {
            // Nombre + favorito
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(
                    text     = product.name,
                    style    = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { onToggleFavorite(product) }) {
                    Icon(
                        imageVector      = if (isFavorite) Icons.Default.Favorite
                        else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorito",
                        tint             = if (isFavorite) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Text(
                text  = product.category,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(4.dp))
            Text(product.description, maxLines = 2, style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(6.dp))
            Text(
                text  = "$${String.format("%.2f", product.price)}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(10.dp))

            // Acciones: ver detalle, carrito, editar, eliminar
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment     = Alignment.CenterVertically
            ) {
                AppButton(
                    text     = "Ver detalle",
                    modifier = Modifier.weight(1f),
                    onClick  = { onViewDetail(product) }
                )
                IconButton(onClick = { onAddToCart(product) }) {
                    Icon(
                        Icons.Default.ShoppingCart,
                        contentDescription = "Al carrito",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = { onEdit(product) }) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Editar",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
                IconButton(onClick = { showDeleteDialog = true }) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
