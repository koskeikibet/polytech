package com.ochieng.polytech.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.repository.TransactionalAccountRepository
import com.ochieng.polytech.dataClasses.Account
import com.ochieng.polytech.dataClasses.DepositRequest
import com.ochieng.polytech.service.DepositApiInstance
import com.ochieng.polytech.service.TransactionalAccountInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
class TransactionalAccountViewModel : ViewModel() {
    private val repository = TransactionalAccountRepository(TransactionalAccountInstance.transactionalAccountsService)
    private val depositService = DepositApiInstance.service

    private val _accounts = MutableStateFlow<List<Account>>(emptyList())
    val accounts: StateFlow<List<Account>> = _accounts

    private val _depositMessage = MutableStateFlow<String?>(null)
    val depositMessage: StateFlow<String?> = _depositMessage

    fun getAccounts(phoneNumber: String) {
        viewModelScope.launch {
            try {
                _accounts.value = repository.fetchAccounts(phoneNumber)
            } catch (_: Exception) {}
        }
    }

    fun makeDeposit(account: Account, msisdn: String, amount: String) {
        viewModelScope.launch {
            try {
                val response = depositService.makeDeposit(
                    DepositRequest(
                        accountNo = account.AccountNo,
                        accountName = account.AccountName,
                        msisdn = msisdn,
                        amount = amount.toDouble()
                    )
                )
                _depositMessage.value = response.message
            } catch (e: Exception) {
                _depositMessage.value = "Deposit failed: ${e.message}"
            }
        }
    }

    fun clearMessage() {
        _depositMessage.value = null
    }
}
