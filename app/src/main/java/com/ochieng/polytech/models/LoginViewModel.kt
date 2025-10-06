package com.ochieng.polytech.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.repository.LoginRepository
import com.ochieng.polytech.service.PreferenceManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException

sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    data class Success(val firstLogin: Int) : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}

class LoginViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState

    private val _storedPhoneNumber = MutableStateFlow<String?>(null)
    val storedPhoneNumber: StateFlow<String?> = _storedPhoneNumber

    private val repository = LoginRepository()

    fun login(phoneNumber: String, pin: String) {
        if (phoneNumber.isBlank() || pin.isBlank()) {
            _uiState.value = LoginUiState.Error("Please input valid credentials.")
            return
        }

        _uiState.value = LoginUiState.Loading

        viewModelScope.launch {
            try {
                val parsedPin = pin.toInt()
                repository.login(
                    phoneNumber = phoneNumber,
                    pin = parsedPin,
                    onResult = { response ->
                        val user = response?.user
                        val firstLogin = user?.firstLogin
                        val name = user?.fullNames
                        val jwt = user?.jwt

                        if (firstLogin != null && name != null && jwt != null) {
                            val formattedNumber = if (phoneNumber.startsWith("254")) {
                                "0" + phoneNumber.substring(3)
                            } else {
                                phoneNumber
                            }

                            _storedPhoneNumber.value = formattedNumber

                            PreferenceManager.savePhoneNumber(formattedNumber)
                            PreferenceManager.saveUserName(name)
                            PreferenceManager.saveJwtToken(jwt) // ✅ Save JWT token here

                            _uiState.value = LoginUiState.Success(firstLogin)
                        } else {
                            _uiState.value = LoginUiState.Error("Invalid response from server.")
                        }
                    },
                    onError = { errorMsg ->
                        val customMessage = when {
                            errorMsg.contains("failed to connect", true) ||
                                    errorMsg.contains("Unable to resolve host", true) ||
                                    errorMsg.contains("timeout", true) -> {
                                "Network error: Please check your internet connection and try again."
                            }
                            errorMsg.contains("401") || errorMsg.contains("Invalid credentials", true) -> {
                                "Incorrect phone number or PIN. Please try again."
                            }
                            else -> "Login failed: $errorMsg"
                        }

                        _uiState.value = LoginUiState.Error(customMessage)
                    }
                )
            } catch (e: NumberFormatException) {
                _uiState.value = LoginUiState.Error("Please input valid credentials.")
            } catch (e: IOException) {
                _uiState.value = LoginUiState.Error("Network error: Please check your internet connection and try again.")
            } catch (e: Exception) {
                _uiState.value = LoginUiState.Error("Unexpected error: ${e.message}")
            }
        }
    }

    fun resetState() {
        _uiState.value = LoginUiState.Idle
    }
}
//package com.ochieng.polytech.models
//
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.ochieng.polytech.service.PreferenceManager
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.launch
//
//sealed class LoginUiState {
//    object Idle : LoginUiState()
//    object Loading : LoginUiState()
//    data class Success(val firstLogin: Int) : LoginUiState()
//    data class Error(val message: String) : LoginUiState()
//}
//
//class LoginViewModel : ViewModel() {
//    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
//    val uiState: StateFlow<LoginUiState> = _uiState
//
//    private val _storedPhoneNumber = MutableStateFlow<String?>(null)
//    val storedPhoneNumber: StateFlow<String?> = _storedPhoneNumber
//
//    fun login(phoneNumber: String, pin: String) {
//        if (phoneNumber.isBlank() || pin.isBlank()) {
//            _uiState.value = LoginUiState.Error("Please input valid credentials.")
//            return
//        }
//
//        _uiState.value = LoginUiState.Loading
//
//        viewModelScope.launch {
//            try {
//                // ✅ Hardcoded login credentials
//                val hardcodedPhone = "0712345678"
//                val hardcodedPin = "1234"
//
//                if (phoneNumber == hardcodedPhone && pin == hardcodedPin) {
//                    val formattedNumber = if (phoneNumber.startsWith("254")) {
//                        "0" + phoneNumber.substring(3)
//                    } else {
//                        phoneNumber
//                    }
//
//                    _storedPhoneNumber.value = formattedNumber
//
//                    // ✅ Hardcoded user data
//                    PreferenceManager.savePhoneNumber(formattedNumber)
//                    PreferenceManager.saveUserName("Test User")
//                    PreferenceManager.saveJwtToken("hardcoded-jwt-token-123")
//
//                    // First login = 0 (false) or 1 (true), you choose
//                    _uiState.value = LoginUiState.Success(firstLogin = 0)
//                } else {
//                    _uiState.value = LoginUiState.Error("Incorrect phone number or PIN. Please try again.")
//                }
//            } catch (e: Exception) {
//                _uiState.value = LoginUiState.Error("Unexpected error: ${e.message}")
//            }
//        }
//    }
//
//    fun resetState() {
//        _uiState.value = LoginUiState.Idle
//    }
//}
//
