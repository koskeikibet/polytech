package com.ochieng.polytech.repository

import LoanBalanceRequest
import LoanBalanceResponse
import com.ochieng.polytech.apis.LoanService
import retrofit2.Response

class LoanBalanceRepository(private val api: LoanService) {
    suspend fun fetchLoanBalance(phone: String): Response<LoanBalanceResponse> {
        val request = LoanBalanceRequest(phone)
        return api.getLoanBalance(request)
    }
}
