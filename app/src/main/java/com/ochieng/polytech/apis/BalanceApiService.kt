package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.BalanceRequest
import com.ochieng.polytech.dataClasses.BalanceResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface BalanceApiService {
    @POST("middleware/BalanceInquiry")
    suspend fun getBalanceInquiry(@Body request: BalanceRequest): Response<BalanceResponse>
}