package com.ochieng.polytech.repository

import com.ochieng.polytech.dataClasses.ManagePinRequest
import com.ochieng.polytech.service.ChangePinClient
import retrofit2.Response

class AuthRepository {
    suspend fun managePin(request: ManagePinRequest): Response<String> =
        ChangePinClient.authApi.managePin(request)
}