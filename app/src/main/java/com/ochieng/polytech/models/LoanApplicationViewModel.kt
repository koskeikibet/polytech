package com.ochieng.polytech.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.apis.LoanApiInstance
import com.ochieng.polytech.dataClasses.LoanApplicationRequest
import com.ochieng.polytech.dataClasses.LoanApplicationResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoanApplicationViewModel : ViewModel() {
    private val _loanResponse = MutableStateFlow<LoanApplicationResponse?>(null)
    val loanResponse: StateFlow<LoanApplicationResponse?> = _loanResponse

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun applyForLoan(request: LoanApplicationRequest) {
        viewModelScope.launch {
            try {
                _loanResponse.value = LoanApiInstance.api.applyLoan(request)
            } catch (e: Exception) {
                _error.value = "Loan application failed: ${e.message}"
            }
        }
    }

    fun clearMessages() {
        _loanResponse.value = null
        _error.value = null
    }
}
