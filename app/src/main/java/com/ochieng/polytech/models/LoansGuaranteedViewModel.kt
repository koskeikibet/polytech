package com.ochieng.polytech.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.apis.LoansGuaranteedService
import com.ochieng.polytech.dataClasses.GuaranteedLoan
import com.ochieng.polytech.service.PreferenceManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LoansGuaranteedViewModel : ViewModel() {

    private val _guaranteedLoans = MutableStateFlow<List<GuaranteedLoan>?>(null)
    val guaranteedLoans: StateFlow<List<GuaranteedLoan>?> = _guaranteedLoans

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val authInterceptor = Interceptor { chain ->
        val token = PreferenceManager.getJwtToken()
        val request = chain.request().newBuilder()
        if (!token.isNullOrEmpty()) {
            request.addHeader("Authorization", "Bearer $token")
        }
        chain.proceed(request.build())
    }

    private val api = Retrofit.Builder()
        .baseUrl("http://197.232.170.121:8600/")
        .client(OkHttpClient.Builder().addInterceptor(authInterceptor).build())
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(LoansGuaranteedService::class.java)

    fun fetchGuaranteedLoans(phoneNumber: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = api.getGuaranteedLoans(mapOf("PhoneNumber" to phoneNumber))
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.StatusCode == "1" && body.guaranteedList.isNotEmpty()) {
                        _guaranteedLoans.value = body.guaranteedList
                        _error.value = null
                    } else {
                        _error.value = body?.StatusDescription ?: "You have not Guaranteed any Loan"
                    }
                } else {
                    _error.value = "No Loans Guaranteed"
                }
            } catch (e: Exception) {
                _error.value = when {
                    e.message?.contains("Unable to resolve host", true) == true ||
                            e.message?.contains("failed to connect", true) == true -> {
                        "Network error: Unable to connect. Check your internet."
                    }
                    e.message?.contains("timeout", true) == true -> {
                        "Request timed out. Try again later or you have no Loans Guaranteed"
                    }
                    else -> "Request error: ${e.localizedMessage}"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }
}
