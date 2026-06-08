package com.example.modularstore.data

import com.example.modularstore.model.Category

interface CategoryRepository {
    fun getAll(): List<Category>
    fun getById(id: Int): Category?
    fun add(category: Category)
    fun update(category: Category)
    fun delete(id: Int)
}

class CategoryRepositoryImpl : CategoryRepository {

    private val categories = mutableListOf(
        Category(id = 1, name = "Computadoras",  description = "Laptops, PCs y accesorios"),
        Category(id = 2, name = "Periféricos",   description = "Teclados, mouse y más"),
        Category(id = 3, name = "Monitores",     description = "Pantallas y displays"),
        Category(id = 4, name = "Audio",         description = "Auriculares y altavoces"),
        Category(id = 5, name = "Almacenamiento",description = "Discos y memorias")
    )

    private var nextId = categories.maxOf { it.id } + 1

    override fun getAll(): List<Category> = categories.toList()

    override fun getById(id: Int): Category? = categories.find { it.id == id }

    override fun add(category: Category) {
        categories.add(category.copy(id = nextId++))
    }

    override fun update(category: Category) {
        val index = categories.indexOfFirst { it.id == category.id }
        if (index != -1) categories[index] = category
    }

    override fun delete(id: Int) {
        categories.removeAll { it.id == id }
    }
}
