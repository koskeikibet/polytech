package com.ochieng.polytech.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.apis.BalanceApiService
import com.ochieng.polytech.dataClasses.AccountBalance
import com.ochieng.polytech.dataClasses.BalanceRequest
import com.ochieng.polytech.service.PreferenceManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class BalanceViewModel : ViewModel() {

    private val _balances = MutableStateFlow<List<AccountBalance>?>(null)
    val balances: StateFlow<List<AccountBalance>?> = _balances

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
        .create(BalanceApiService::class.java)

    fun fetchBalances(phoneNumber: String) {
        viewModelScope.launch {
            try {
                val response = api.getBalanceInquiry(BalanceRequest(phoneNumber))
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.StatusCode == "200") {
                        _balances.value = body.Balances
                    } else {
                        _error.value = body?.StatusDescription ?: "Unknown error"
                    }
                } else {
                    _error.value = "Server Error: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = "We’re experiencing temporary server issues. " +
                        "Please try again shortly. If the problem persists, contact support."
            }
        }
    }
}
