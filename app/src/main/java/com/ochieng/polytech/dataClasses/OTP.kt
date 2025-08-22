package com.ochieng.polytech.dataClasses


data class SendOtpRequest(val phoneNumber: String)
data class VerifyOtpRequest(val phoneNumber: String, val otp: Int)
