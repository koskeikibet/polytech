package com.ochieng.polytech.dataClasses

data class DepositRequest(
    val accountNo: String,
    val accountName: String,
    val msisdn: String,
    val amount: Double
)

data class DepositResponse(
    val status: String,
    val message: String,
    val documentNo: String
)
