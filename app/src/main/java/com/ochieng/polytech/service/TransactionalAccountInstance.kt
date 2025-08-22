package com.ochieng.polytech.service

import com.ochieng.polytech.apis.TransactionalAccountsService
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object TransactionalAccountInstance {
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

    val transactionalAccountsService: TransactionalAccountsService by lazy {
        Retrofit.Builder()
            .baseUrl("http://197.232.170.121:8600/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TransactionalAccountsService::class.java)
    }
}
