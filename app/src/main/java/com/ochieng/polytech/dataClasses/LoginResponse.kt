package com.ochieng.polytech.dataClasses

data class LoginResponse(
    val message: String,
    val user: User,
    val status: String
)

data class User(
    val id: Int,
    val jwt: String,
    val fullNames: String,
    val phoneNumber: String,
    val saccoCode: Int,
    val idNumber: String,
    val dateOfBirth: String,
    val emailAddress: String,
    val gender: String,
    val pin: String,
    val firstLogin: Int
)
