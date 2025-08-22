package com.ochieng.polytech.dataClasses

data class FirstLoginRequest(
    val phoneNumber: String,
    val NewPin: String,
    val ConfirmPin: String
)
