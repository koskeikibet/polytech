//package com.ochieng.polytech.models
//
//import androidx.compose.runtime.mutableStateOf
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.ochieng.polytech.repository.OtpRepository
//import kotlinx.coroutines.launch
//
//class OtpViewModel : ViewModel() {
//    private val repository = OtpRepository()
//
//    var isLoading = mutableStateOf(false)
//    var errorMessage = mutableStateOf<String?>(null)
//    var isVerified = mutableStateOf(false)
//
//    fun sendOtp(phoneNumber: String) {
//        isLoading.value = true
//        errorMessage.value = null
//        viewModelScope.launch {
//            val result = repository.sendOtp(phoneNumber)
//            isLoading.value = false
//            if (result.isFailure) {
//                errorMessage.value = result.exceptionOrNull()?.message
//            }
//        }
//    }
//
//    fun verifyOtp(phoneNumber: String, otp: Int) {
//        isLoading.value = true
//        errorMessage.value = null
//        viewModelScope.launch {
//            val result = repository.verifyOtp(phoneNumber, otp)
//            isLoading.value = false
//            isVerified.value = result.isSuccess
//            if (result.isFailure) {
//                errorMessage.value = "We’re experiencing temporary server issues. " +
//                        "Please try again shortly. If the problem persists, contact support."
//            }
//        }
//    }
//}
package com.ochieng.polytech.models

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.repository.OtpRepository
import kotlinx.coroutines.launch

class OtpViewModel : ViewModel() {
    private val repository = OtpRepository()
    private val isTesting = true // 👈 toggle this to false when using real API

    var isLoading = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)
    var isVerified = mutableStateOf(false)

    fun sendOtp(phoneNumber: String) {
        if (isTesting) {
            // Skip API call, pretend OTP was sent successfully
            errorMessage.value = null
            return
        }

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
        if (isTesting) {
            // Skip API call, only accept 123456 as valid OTP
            isLoading.value = false
            errorMessage.value = null
            if (otp == 123456) {
                isVerified.value = true
            } else {
                errorMessage.value = "Invalid OTP (use 123456 in test mode)"
            }
            return
        }

        // Real API call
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
