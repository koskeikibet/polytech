package com.ochieng.polytech.models

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.repository.OtpRepository
import kotlinx.coroutines.launch

class OtpViewModel : ViewModel() {
    private val repository = OtpRepository()

    var isLoading = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)
    var isVerified = mutableStateOf(false)

    fun sendOtp(phoneNumber: String) {
        isLoading.value = true
        errorMessage.value = null
        viewModelScope.launch {
            val result = repository.sendOtp(phoneNumber)
            isLoading.value = false
            if (result.isFailure) {
                errorMessage.value = result.exceptionOrNull()?.message
            }
        }
    }

    fun verifyOtp(phoneNumber: String, otp: Int) {
        isLoading.value = true
        errorMessage.value = null
        viewModelScope.launch {
            val result = repository.verifyOtp(phoneNumber, otp)
            isLoading.value = false
            isVerified.value = result.isSuccess
            if (result.isFailure) {
                errorMessage.value = "We’re experiencing temporary server issues. " +
                        "Please try again shortly. If the problem persists, contact support."
            }
        }
    }
}
