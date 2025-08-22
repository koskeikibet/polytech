package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.AccountRequest
import com.ochieng.polytech.dataClasses.AccountResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface TransactionalAccountsService {
    @POST("middleware/GetTransactionalAccounts")
    suspend fun getAccounts(@Body request: AccountRequest): AccountResponse
}