package com.ochieng.polytech.dataClasses

data class BalanceRequest(
    val PhoneNumber: String
)



data class AccountBalance(
    val AccountNo: String,
    val AccountName: String,
    val AccountBalance: String
)


data class BalanceResponse(
    val StatusCode: String,
    val StatusDescription: String,
    val Balances: List<AccountBalance>
)
