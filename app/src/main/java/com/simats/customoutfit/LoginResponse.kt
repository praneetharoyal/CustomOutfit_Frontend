package com.simats.customoutfit

data class LoginResponse(
    val status: String,
    val message: String,
    val user: User?,
    val session_started: Boolean
)

data class User(
    val id: Int,
    val username: String,
    val email: String,
    val phone: String,
    val user_type: String
)
