package com.ochieng.polytech.service

import com.ochieng.polytech.apis.OTPService
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object OTPClient {
    private const val BASE_URL = "http://197.232.170.121:8599/"

    private val authInterceptor = Interceptor { chain ->
        val token = PreferenceManager.getJwtToken()
        val originalRequest: Request = chain.request()

        val requestWithAuth = if (!token.isNullOrEmpty()) {
            originalRequest.newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            originalRequest
        }

        chain.proceed(requestWithAuth)
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .build()

    val otpService: OTPService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(OTPService::class.java)
    }
}
