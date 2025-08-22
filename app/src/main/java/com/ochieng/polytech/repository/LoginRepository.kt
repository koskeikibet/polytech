package com.ochieng.polytech.repository

import com.ochieng.polytech.dataClasses.LoginRequest
import com.ochieng.polytech.dataClasses.LoginResponse
import com.ochieng.polytech.service.LoginClient
import com.ochieng.polytech.service.PreferenceManager
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginRepository {

    fun login(
        phoneNumber: String,
        pin: Int,
        onResult: (LoginResponse?) -> Unit,
        onError: (String) -> Unit
    ) {
        val request = LoginRequest(pin, phoneNumber)
        LoginClient.loginService.login(request).enqueue(object : Callback<LoginResponse> {
            override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                if (response.isSuccessful) {
                    PreferenceManager.savePhoneNumber(phoneNumber)
                    onResult(response.body())
                } else {
                    onError("Login failed: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                onError("Network error: ${t.localizedMessage}")
            }
        })
    }


}
