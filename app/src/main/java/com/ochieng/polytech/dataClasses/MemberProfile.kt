package com.ochieng.polytech.dataClasses

data class MemberProfileRequest(
    val PhoneNumber: String
)


data class MemberProfileResponse(
    val StatusCode: String,
    val StatusDescription: String,
    val MemberInfo: List<Member>
)

data class Member(
    val MemberNumber: String,
    val MemberName: String,
    val EmailAddress: String,
    val AccountStatus: String,
    val MobileNumber: String,
    val IdNumber: String,
    val AccountCategory: String,
    val Gender: String
)