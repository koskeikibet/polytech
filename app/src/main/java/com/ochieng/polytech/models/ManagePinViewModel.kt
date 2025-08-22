package com.ochieng.polytech.models
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.dataClasses.ManagePinRequest
import com.ochieng.polytech.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ManagePinViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _statusMessage = MutableStateFlow("")
    val statusMessage: StateFlow<String> get() = _statusMessage

    fun changePin(request: ManagePinRequest) {
        viewModelScope.launch {
            try {
                val response = repository.managePin(request)
                _statusMessage.value = response.body() ?: "Unknown error"
            } catch (e: Exception) {
                _statusMessage.value = "Failed: ${e.localizedMessage}"
            }
        }
    }

    fun clearStatusMessage() { _statusMessage.value = "" }
}

