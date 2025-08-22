package com.ochieng.polytech.dataClasses

data class ManagePinRequest(
    val phoneNumber: String,
    val OldPin: String,
    val NewPin: String,
    val ConfirmPin: String
)

data class ManagePinResponse(
    val StatusCode: String,
    val StatusDescription: String
)
