package com.evalenzuela.navigation.data.repository

import com.evalenzuela.navigation.data.model.Item


class SampleRepository {
    private val items = List(20) { index ->
        Item(
            id = index,
            title = "Item #$index",
            description = "Descripción detallada del item $index."
        )
    }

    fun getAll(): List<Item> = items
    fun getById(id: Int): Item? = items.find { it.id == id }
}