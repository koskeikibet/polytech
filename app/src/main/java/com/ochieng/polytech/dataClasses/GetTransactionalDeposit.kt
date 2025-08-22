package com.ochieng.polytech.dataClasses

data class Account(
    val AccountNo: String,
    val AccountName: String
)

data class AccountRequest(
    val PhoneNumber: String
)

data class AccountResponse(
    val StatusCode: String,
    val StatusDescription: String,
    val Accounts: List<Account>
)
