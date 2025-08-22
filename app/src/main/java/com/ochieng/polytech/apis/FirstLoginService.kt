package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.FirstLoginRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface FirstLoginService {
    @POST("api/registration/firstloginpin")
    suspend fun changePin(@Body firstRequest: FirstLoginRequest): Response<Unit>
}
