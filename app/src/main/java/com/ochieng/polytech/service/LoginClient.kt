package com.ochieng.polytech.service

import com.ochieng.polytech.apis.LoginService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object LoginClient {

    private const val BASE_URL = "http://192.168.1.253:8600/"

    val loginService: LoginService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(LoginService::class.java)
    }
}