package com.ochieng.polytech.models

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.State
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.dataClasses.MiniStatementResponse
import com.ochieng.polytech.service.MinistatementInstance
import kotlinx.coroutines.launch

class StatementViewModel : ViewModel() {
    private val _statement = mutableStateOf<MiniStatementResponse?>(null)
    val statement: State<MiniStatementResponse?> = _statement

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    fun fetchStatement(phoneNumber: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = MinistatementInstance.api.getMiniStatement(mapOf("PhoneNumber" to phoneNumber))
                _statement.value = response
            } catch (e: Exception) {
                _error.value = when {
                    e.message?.contains("failed to connect", true) == true ||
                            e.message?.contains("Unable to resolve host", true) == true ||
                            e.message?.contains("timeout", true) == true -> {
                        "Network error: Please check your internet connection and try again."
                    }
                    else -> "Something went wrong. Please try again later."
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}
