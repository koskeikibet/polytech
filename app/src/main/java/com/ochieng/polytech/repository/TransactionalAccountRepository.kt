package com.ochieng.polytech.repository

import com.ochieng.polytech.apis.TransactionalAccountsService
import com.ochieng.polytech.dataClasses.Account
import com.ochieng.polytech.dataClasses.AccountRequest
import com.ochieng.polytech.service.TransactionalAccountInstance

class TransactionalAccountRepository(transactionalAccountsService: TransactionalAccountsService) {
    suspend fun fetchAccounts(phoneNumber: String): List<Account> {
        val request = AccountRequest(phoneNumber)
        val response = TransactionalAccountInstance.transactionalAccountsService.getAccounts(request)
        return if (response.StatusCode == "000") response.Accounts else emptyList()
    }
}

