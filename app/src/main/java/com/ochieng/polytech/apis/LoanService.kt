package com.ochieng.polytech.apis

import LoanBalanceRequest
import LoanBalanceResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface LoanService {
    @POST("middleware/LoanBalance")
    suspend fun getLoanBalance(@Body request: LoanBalanceRequest): Response<LoanBalanceResponse>
}
