package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.LoanApplicationRequest
import com.ochieng.polytech.dataClasses.LoanApplicationResponse
import com.ochieng.polytech.service.RetrofitInstance
import retrofit2.http.Body
import retrofit2.http.POST

interface LoanApi {
    @POST("middleware/ApplyLoan")
    suspend fun applyLoan(@Body request: LoanApplicationRequest): LoanApplicationResponse
}

object LoanApiInstance {
    val api: LoanApi by lazy {
        RetrofitInstance.retrofit.create(LoanApi::class.java)
    }
}
