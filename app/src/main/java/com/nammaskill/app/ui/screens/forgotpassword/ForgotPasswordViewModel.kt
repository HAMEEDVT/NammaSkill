package com.nammaskill.app.ui.screens.forgotpassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ForgotPasswordState {
    object Idle : ForgotPasswordState()
    object Loading : ForgotPasswordState()
    data class OtpSent(val email: String, val phone: String, val otp: String) : ForgotPasswordState()
    data class Error(val message: String) : ForgotPasswordState()
}

@HiltViewModel
class ForgotPasswordViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow<ForgotPasswordState>(ForgotPasswordState.Idle)
    val state = _state.asStateFlow()

    fun sendOtp(email: String) {
        if (email.isBlank()) {
            _state.value = ForgotPasswordState.Error("Please enter email")
            return
        }

        viewModelScope.launch {
            _state.value = ForgotPasswordState.Loading
            val user = userRepository.generateOtpForUser(email)
            if (user != null) {
                _state.value = ForgotPasswordState.OtpSent(email, user.phone, user.otp ?: "")
            } else {
                _state.value = ForgotPasswordState.Error("User not found")
            }
        }
    }

    fun resetState() {
        _state.value = ForgotPasswordState.Idle
    }
}
