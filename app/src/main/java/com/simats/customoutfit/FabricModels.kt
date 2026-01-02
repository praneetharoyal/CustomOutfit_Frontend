package com.simats.customoutfit

data class Fabric(
    val id: Int,
    val name: String,
    val type: String,
    val price: String,
    val description: String,
    val image: String
)

data class FabricResponse(
    val status: String,
    val message: String,
    val fabrics: List<Fabric>? = null
)

data class CommonResponse(
    val status: String,
    val message: String
)
