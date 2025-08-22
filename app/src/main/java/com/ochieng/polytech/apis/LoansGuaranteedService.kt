package com.ochieng.polytech.apis
import com.ochieng.polytech.dataClasses.LoansGuaranteedResponse
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.Response

interface LoansGuaranteedService {
    @POST("middleware/LoanGuaranteed")
    suspend fun getGuaranteedLoans(@Body body: Map<String, String>): Response<LoansGuaranteedResponse>
}
