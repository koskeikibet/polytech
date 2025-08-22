package com.ochieng.polytech.repository

import com.ochieng.polytech.apis.OTPService
import com.ochieng.polytech.dataClasses.SendOtpRequest
import com.ochieng.polytech.dataClasses.VerifyOtpRequest
import com.ochieng.polytech.service.OTPClient


class OtpRepository(private val otpService: OTPService = OTPClient.otpService) {
    suspend fun sendOtp(phoneNumber: String): Result<Unit> = try {
        val response = otpService.sendOtp(SendOtpRequest(phoneNumber))
        if (response.isSuccessful) Result.success(Unit)
        else Result.failure(Exception("Failed to send OTP"))
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun verifyOtp(phoneNumber: String, otp: Int): Result<Unit> = try {
        val response = otpService.verifyOtp(VerifyOtpRequest(phoneNumber, otp))
        if (response.isSuccessful) Result.success(Unit)
        else Result.failure(Exception("Invalid OTP"))
    } catch (e: Exception) {
        Result.failure(e)
    }
}
