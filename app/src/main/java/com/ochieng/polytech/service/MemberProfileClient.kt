package com.ochieng.polytech.service

import com.ochieng.polytech.apis.MemberProfileService
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object MemberProfileClient {
    private val authInterceptor = Interceptor { chain ->
        val token = PreferenceManager.getJwtToken()
        val request = chain.request().newBuilder()
        if (!token.isNullOrEmpty()) {
            request.addHeader("Authorization", "Bearer $token")
        }
        chain.proceed(request.build())
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("http://192.168.1.253:8601/")
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val service: MemberProfileService = retrofit.create(MemberProfileService::class.java)
}
