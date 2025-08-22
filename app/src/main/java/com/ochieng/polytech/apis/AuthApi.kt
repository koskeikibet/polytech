package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.ManagePinRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
interface AuthApi {
        @POST("api/registration/Managepin")
        suspend fun managePin(@Body request: ManagePinRequest): Response<String>
}

