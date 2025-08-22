package com.ochieng.polytech.service

import com.ochieng.polytech.apis.LoginService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object LoginClient {

    private const val BASE_URL = "http://197.232.170.121:8599/"

    val loginService: LoginService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(LoginService::class.java)
    }
}