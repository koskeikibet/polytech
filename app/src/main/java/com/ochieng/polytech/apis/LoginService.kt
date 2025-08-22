package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.LoginRequest
import com.ochieng.polytech.dataClasses.LoginResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface LoginService {
    @Headers("Content-Type: application/json")
    @POST("api/registration/LogIn")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

}
