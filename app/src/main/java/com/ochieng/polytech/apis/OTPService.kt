package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.SendOtpRequest
import com.ochieng.polytech.dataClasses.VerifyOtpRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface OTPService {
    @POST("api/registration/SendOTP")
    suspend fun sendOtp(@Body request: SendOtpRequest): Response<Unit>

    @POST("api/registration/VerifyOTP")
    suspend fun verifyOtp(@Body request: VerifyOtpRequest): Response<Unit>
}
