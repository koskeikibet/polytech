package com.ochieng.polytech.apis

import com.ochieng.polytech.dataClasses.MemberProfileRequest
import com.ochieng.polytech.dataClasses.MemberProfileResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface MemberProfileService {
    @Headers("Content-Type: application/json")
    @POST("middleware/MemberProfile")
    fun getMemberProfile(@Body request: MemberProfileRequest): Call<MemberProfileResponse>
}
