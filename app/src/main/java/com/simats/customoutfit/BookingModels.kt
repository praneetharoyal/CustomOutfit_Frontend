package com.simats.customoutfit

data class Booking(
    val id: String,
    val customerName: String,
    val serviceType: String,
    val status: String, // Pending, Confirmed, Completed, Cancelled
    val date: String,
    val amount: String,
    val phone: String,
    val address: String,
    val description: String
)
