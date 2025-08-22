package com.ochieng.polytech.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.dataClasses.Account
import com.ochieng.polytech.service.PreferenceManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException

class WithdrawViewModel : ViewModel() {

    private val _responseMessage = MutableStateFlow("")
    val responseMessage: StateFlow<String> = _responseMessage

    private val client = OkHttpClient()

    fun withdraw(account: Account, phoneNumber: String, amount: String, onDone: () -> Unit) {
        viewModelScope.launch {
            try {
                val json = JSONObject().apply {
                    put("accountNo", account.AccountNo)
                    put("accountName", account.AccountName)
                    put("msisdn", phoneNumber)
                    put("amount", amount.toDoubleOrNull() ?: 0.0)
                }

                val requestBody = json.toString().toRequestBody("application/json".toMediaType())
                val token = PreferenceManager.getJwtToken()

                val requestBuilder = Request.Builder()
                    .url("http://197.232.170.121:8600/middleware/Withdrawals")
                    .post(requestBody)
                    .addHeader("Content-Type", "application/json")

                if (!token.isNullOrEmpty()) {
                    requestBuilder.addHeader("Authorization", "Bearer $token")
                }

                val request = requestBuilder.build()

                client.newCall(request).enqueue(object : Callback {
                    override fun onFailure(call: Call, e: IOException) {
                        _responseMessage.value = "Network error: ${e.localizedMessage}"
                        onDone()
                    }

                    override fun onResponse(call: Call, response: Response) {
                        val responseText = response.body?.string()
                        try {
                            val responseJson = JSONObject(responseText ?: "{}")
                            val status = responseJson.optString("status", "")
                            val message = responseJson.optString("message", "")
                            val statusDescription = responseJson.optString("statusDescription", "")

                            _responseMessage.value = when (status.lowercase()) {
                                "success" -> {
                                    "Your withdrawal request has been received successfully. Wait for the SMS confirmation."
                                }
                                else -> {
                                    if (statusDescription.isNotBlank()) {
                                        "Failed: $statusDescription"
                                    } else {
                                        "Something went wrong: $message"
                                    }
                                }
                            }

                        } catch (e: Exception) {
                            _responseMessage.value = "Response parsing error: ${e.localizedMessage}"
                        } finally {
                            onDone()
                        }
                    }
                })

            } catch (e: Exception) {
                _responseMessage.value = "Unexpected error: ${e.localizedMessage}"
                onDone()
            }
        }
    }

    fun clearMessage() {
        _responseMessage.value = ""
    }
}
