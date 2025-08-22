package com.ochieng.polytech.repository
import com.ochieng.polytech.dataClasses.MemberProfileRequest
import com.ochieng.polytech.dataClasses.MemberProfileResponse
import com.ochieng.polytech.service.MemberProfileClient
import com.ochieng.polytech.service.PreferenceManager
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProfileRepository {
    fun fetchProfile(
        onSuccess: (MemberProfileResponse) -> Unit,
        onError: (String) -> Unit
    ) {
        var phone = PreferenceManager.getPhoneNumber()

        if (phone.isNullOrEmpty()) {
            onError("No phone number found")
            return
        }

        if (phone.startsWith("254") && phone.length >= 12) {
            phone = phone.replaceFirst("254", "0")
        }

        val request = MemberProfileRequest(PhoneNumber = phone)

        MemberProfileClient.service.getMemberProfile(request)
            .enqueue(object : Callback<MemberProfileResponse> {
                override fun onResponse(
                    call: Call<MemberProfileResponse>,
                    response: Response<MemberProfileResponse>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        onSuccess(response.body()!!)
                    } else {
                        onError("Error: ${response.code()}")
                    }
                }

                override fun onFailure(call: Call<MemberProfileResponse>, t: Throwable) {
                    onError("Network error: ${t.localizedMessage}")
                }
            })
    }
}
