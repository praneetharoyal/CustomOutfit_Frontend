package com.simats.customoutfit

data class GenericItem(
    val id: Int,
    val name: String,
    val type: String,
    val price: String,
    val description: String,
    val image: String,
    val category: String // "clothes", "front_neck", "back_neck", "sleeves"
)

data class ItemResponse(
    val status: String,
    val message: String,
    val items: List<GenericItem>? = null
)
