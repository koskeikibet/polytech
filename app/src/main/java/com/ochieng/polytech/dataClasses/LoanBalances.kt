data class LoanBalanceRequest(
    val PhoneNumber: String
)

data class LoanBalanceResponse(
    val StatusCode: String,
    val StatusDescription: String,
    val DocumentNo: String?,
    val Phone: String?,
    val LoanBalances: List<LoanBalanceItem>
)

data class LoanBalanceItem(
    val LoanNo: String,
    val ProductType: String,
    val BalanceAmount: Int
)
