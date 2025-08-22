package com.ochieng.polytech.models

import LoanBalanceResponse
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.apis.LoanService
import com.ochieng.polytech.repository.LoanBalanceRepository
import com.ochieng.polytech.service.PreferenceManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LoanBalanceViewModel : ViewModel() {

    private val authInterceptor = Interceptor { chain ->
        val token = PreferenceManager.getJwtToken()
        val requestBuilder = chain.request().newBuilder()
        if (!token.isNullOrEmpty()) {
            requestBuilder.addHeader("Authorization", "Bearer $token")
        }
        chain.proceed(requestBuilder.build())
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .build()

    private val loanService: LoanService = Retrofit.Builder()
        .baseUrl("http://197.232.170.121:8600/")
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(LoanService::class.java)

    private val repository = LoanBalanceRepository(loanService)

    private val _balanceResponse = MutableStateFlow<LoanBalanceResponse?>(null)
    val balanceResponse: StateFlow<LoanBalanceResponse?> = _balanceResponse

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun fetchLoanBalance(phoneNumber: String) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                val response = repository.fetchLoanBalance(phoneNumber)
                if (response.isSuccessful && response.body() != null) {
                    _balanceResponse.value = response.body()
                } else {
                    _error.value = response.message() ?: "Unknown error"
                }
            } catch (e: Exception) {
                _error.value = "We’re experiencing temporary server issues. " +
                        "Please try again shortly. If the problem persists, contact support."
            } finally {
                _loading.value = false
            }
        }
    }
    fun clearError() {
        _error.value = null
    }
}
