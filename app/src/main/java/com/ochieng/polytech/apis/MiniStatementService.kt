package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.MiniStatementResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface MiniStatementService {
    @POST("middleware/MiniStatement")
    suspend fun getMiniStatement(@Body body: Map<String, String>): MiniStatementResponse
}