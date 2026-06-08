package com.example.modularstore.model

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: String = "General",
    val imageUrl: String = ""
)