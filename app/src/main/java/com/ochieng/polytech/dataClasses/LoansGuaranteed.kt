package com.ochieng.polytech.dataClasses


data class LoansGuaranteedResponse(
    val StatusCode: String,
    val StatusDescription: String,
    val guaranteedList: List<GuaranteedLoan>
)

data class GuaranteedLoan(
    val name: String,
    val amount: String
)
