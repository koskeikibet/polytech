package com.ochieng.polytech.dataClasses

data class LoanLimitRequest(
    val PhoneNumber: String
)

data class LoanLimitResponse(
    val StatusCode: String,
    val StatusDescription: String,
    val LimitAmount: String,
    val Message: String
)

data class LoanApplicationRequest(
    val PhoneNumber: String,
    val AccountNo: String,
    val AmountApplied: Int,
    val RepaymentPeriod: Int,
    val Narration: String
)

data class LoanApplicationResponse(
    val StatusCode: String,
    val StatusDescription: String,
    val DocumentNo: String
)

