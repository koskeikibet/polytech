package com.ochieng.polytech.models

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.dataClasses.Guarantor
import com.ochieng.polytech.service.PreferenceManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

class GuarantorViewModel : ViewModel() {
    val guarantors = mutableStateOf<List<Guarantor>?>(null)
    val error = mutableStateOf<String?>(null)

    fun fetchGuarantors(phoneNumber: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val json = JSONObject().apply {
                    put("PhoneNumber", phoneNumber)
                }
                val mediaType = "application/json".toMediaTypeOrNull()
                val body = json.toString().toRequestBody(mediaType)

                val token = PreferenceManager.getJwtToken()
                val request = Request.Builder()
                    .url("http://197.232.170.121:8600/middleware/LoanGuarantors")
                    .post(body)
                    .addHeader("Content-Type", "application/json")
                    .apply {
                        if (!token.isNullOrEmpty()) {
                            addHeader("Authorization", "Bearer $token")
                        }
                    }
                    .build()

                val client = OkHttpClient()
                val response = client.newCall(request).execute()
                val responseBody = response.body?.string()

                if (response.isSuccessful && responseBody != null) {
                    val jsonResponse = JSONObject(responseBody)
                    val list = jsonResponse.getJSONArray("guarantorsList")
                    val tempList = mutableListOf<Guarantor>()

                    for (i in 0 until list.length()) {
                        val item = list.getJSONObject(i)
                        tempList.add(
                            Guarantor(
                                name = item.getString("name"),
                                amount = item.getString("amount")
                            )
                        )
                    }
                    guarantors.value = tempList
                } else {
                    error.value = "Failed to fetch guarantor data. Please try again later."
                }
            } catch (e: Exception) {
                error.value = "We’re experiencing temporary server issues. " +
                        "Please try again shortly. If the problem persists, contact support."
            }
        }
    }
}
