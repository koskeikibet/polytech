package com.ochieng.polytech.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ochieng.polytech.repository.ProfileRepository
import com.ochieng.polytech.dataClasses.Member
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {
    private val repo = ProfileRepository()

    private val _memberInfo = MutableStateFlow<Member?>(null)
    val memberInfo: StateFlow<Member?> = _memberInfo

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun loadProfile() {
        viewModelScope.launch {
            repo.fetchProfile(
                onSuccess = { response ->
                    val member = response.MemberInfo.firstOrNull()
                    if (member != null) {
                        _memberInfo.value = member
                    } else {
                        _error.value = "No profile data returned"
                    }
                },
                onError = { errorMsg ->
                    _error.value = "We’re experiencing temporary server issues. " +
                            "Please try again shortly. If the problem persists, contact support."
                }
            )
        }
    }
}
