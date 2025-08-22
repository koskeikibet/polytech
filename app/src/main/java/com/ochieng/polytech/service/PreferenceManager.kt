package com.ochieng.polytech.service

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

object PreferenceManager {
    private const val PREF_NAME = "polytech_prefs"

    private const val KEY_PHONE_NUMBER = "phone_number"
    private const val KEY_USER_NAME = "user_name"
    private const val KEY_ACCOUNTS_JSON = "accounts_json"
    private const val KEY_JWT_TOKEN = "jwt_token"

    private lateinit var preferences: SharedPreferences

    fun init(context: Context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun saveJwtToken(token: String) {
        preferences.edit { putString(KEY_JWT_TOKEN, token) }
    }

    fun getJwtToken(): String? {
        return preferences.getString(KEY_JWT_TOKEN, null)
    }

    fun clearJwtToken() {
        preferences.edit { remove(KEY_JWT_TOKEN) }
    }

    fun savePhoneNumber(phoneNumber: String) {
        val formattedNumber = if (phoneNumber.startsWith("254")) {
            "0" + phoneNumber.removePrefix("254")
        } else {
            phoneNumber
        }
        preferences.edit { putString(KEY_PHONE_NUMBER, formattedNumber) }
    }

    fun getPhoneNumber(): String? {
        return preferences.getString(KEY_PHONE_NUMBER, null)
    }

    fun clearPhoneNumber() {
        preferences.edit { remove(KEY_PHONE_NUMBER) }
    }

    fun saveUserName(userName: String) {
        preferences.edit { putString(KEY_USER_NAME, userName) }
    }

    fun getUserName(): String? {
        return preferences.getString(KEY_USER_NAME, null)
    }

    fun clearUserName() {
        preferences.edit { remove(KEY_USER_NAME) }
    }


    fun saveAccountsJson(accountsJson: String) {
        preferences.edit { putString(KEY_ACCOUNTS_JSON, accountsJson) }
    }

    fun getAccountsJson(): String? {
        return preferences.getString(KEY_ACCOUNTS_JSON, null)
    }

    fun clearAccountsJson() {
        preferences.edit { remove(KEY_ACCOUNTS_JSON) }
    }

    fun clear() {
        preferences.edit { clear() }
    }
}
