package com.ochieng.polytech.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.apis.LoanApiService
import com.ochieng.polytech.dataClasses.LoanLimitResponse
import com.ochieng.polytech.service.PreferenceManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LoanLimitViewModel : ViewModel() {

    private val _loanLimit = MutableStateFlow<LoanLimitResponse?>(null)
    val loanLimit: StateFlow<LoanLimitResponse?> = _loanLimit

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val authInterceptor = Interceptor { chain ->
        val token = PreferenceManager.getJwtToken()
        val request = chain.request().newBuilder()
        if (!token.isNullOrEmpty()) {
            request.addHeader("Authorization", "Bearer $token")
        }
        chain.proceed(request.build())
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .build()

    private val api = Retrofit.Builder()
        .baseUrl("http://197.232.170.121:8600/")
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(LoanApiService::class.java)

    fun checkLoanLimit(phoneNumber: String) {
        viewModelScope.launch {
            _loading.value = true
            try {
                val response = api.checkLoanLimit(mapOf("PhoneNumber" to phoneNumber))
                _loanLimit.value = response
            } catch (e: Exception) {
                _error.value = ("We’re experiencing temporary server issues. " +
                        "Please try again shortly. If the problem persists, contact support.")
            } finally {
                _loading.value = false
            }
        }
    }
    fun clearError() {
        _error.value = null
    }
}
