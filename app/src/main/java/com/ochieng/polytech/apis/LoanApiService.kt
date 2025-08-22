package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.LoanLimitResponse
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface LoanApiService {
    @Headers("Content-Type: application/json")
    @POST("middleware/LoanQualifier")
    suspend fun checkLoanLimit(@Body request: Map<String, String>): LoanLimitResponse
}