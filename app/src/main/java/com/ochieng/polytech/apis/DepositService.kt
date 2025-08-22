package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.DepositRequest
import com.ochieng.polytech.dataClasses.DepositResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface DepositService {
    @POST("middleware/Deposits")
    suspend fun makeDeposit(@Body request: DepositRequest): DepositResponse
}
