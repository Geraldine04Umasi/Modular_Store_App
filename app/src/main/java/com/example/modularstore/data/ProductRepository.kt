package com.example.modularstore.data

import com.example.modularstore.model.Product
interface ProductRepository {
    fun getAll(): List<Product>
    fun getById(id: Int): Product?
    fun add(product: Product)
    fun update(product: Product)
    fun delete(id: Int)
    fun search(query: String): List<Product>
    fun getByCategory(category: String): List<Product>
}

class ProductRepositoryImpl : ProductRepository {

    private val products = mutableListOf(
        Product(
            id = 1,
            name = "Laptop Gamer",
            description = "Potente laptop con RTX 4070 y Ryzen 9. Ideal para gaming y desarrollo. Pantalla 144Hz, 32GB RAM, SSD 1TB.",
            price = 2500.0,
            category = "Computadoras",
            imageUrl = "https://images.unsplash.com/photo-1548611635-b6e7827d7d4a?w=400&h=200&fit=crop"
        ),
        Product(
            id = 2,
            name = "Mechanical Keyboard",
            description = "Teclado mecánico RGB con switches Blue. Retroiluminación personalizable, anti-ghosting, conectividad USB-C.",
            price = 120.0,
            category = "Periféricos",
            imageUrl = "https://images.unsplash.com/photo-1712396901531-605f06a423aa?w=400&h=200&fit=crop"
        ),
        Product(
            id = 3,
            name = "Gaming Mouse",
            description = "Mouse gaming de 16000 DPI con 7 botones programables. Sensor óptico de precisión, cable trenzado.",
            price = 75.0,
            category = "Periféricos",
            imageUrl = "https://images.unsplash.com/photo-1636489895903-931c009d3574?w=400&h=200&fit=crop"
        ),
        Product(
            id = 4,
            name = "Monitor 4K",
            description = "Monitor 27 pulgadas 4K UHD, panel IPS, 144Hz, HDR400. Perfecto para diseño y gaming competitivo.",
            price = 650.0,
            category = "Monitores",
            imageUrl = "https://images.unsplash.com/photo-1669723008519-3b5043b5b826?w=400&h=200&fit=crop"
        ),
        Product(
            id = 5,
            name = "Headset Pro",
            description = "Auriculares gaming 7.1 surround, micrófono con cancelación de ruido, almohadillas de espuma viscoelástica.",
            price = 95.0,
            category = "Audio",
            imageUrl = "https://images.unsplash.com/photo-1713707343787-94c85c3ec8b0?w=400&h=200&fit=crop"
        )
    )

    private var nextId = products.maxOf { it.id } + 1

    override fun getAll(): List<Product> = products.toList()

    override fun getById(id: Int): Product? = products.find { it.id == id }

    override fun add(product: Product) {
        products.add(product.copy(id = nextId++))
    }

    override fun update(product: Product) {
        val index = products.indexOfFirst { it.id == product.id }
        if (index != -1) products[index] = product
    }

    override fun delete(id: Int) {
        products.removeAll { it.id == id }
    }

    override fun search(query: String): List<Product> {
        if (query.isBlank()) return products.toList()
        val q = query.trim().lowercase()
        return products.filter {
            it.name.lowercase().contains(q) ||
                    it.category.lowercase().contains(q) ||
                    it.description.lowercase().contains(q)
        }
    }

    override fun getByCategory(category: String): List<Product> =
        products.filter { it.category == category }
}
