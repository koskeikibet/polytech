package com.ochieng.polytech.dataClasses

data class MiniStatementResponse(
    val StatusCode: String,
    val StatusDescription: String,
    val DocumentNo: String,
    val AccountNo: String,
    val TransactionLines: List<TransactionLine>
)

data class TransactionLine(
    val PostingDate: String,
    val Description: String,
    val Amount: String
)
