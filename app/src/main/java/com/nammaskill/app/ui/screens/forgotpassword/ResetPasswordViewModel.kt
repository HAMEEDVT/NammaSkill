package com.nammaskill.app.ui.screens.forgotpassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ResetPasswordState {
    object Idle : ResetPasswordState()
    object Loading : ResetPasswordState()
    object Success : ResetPasswordState()
    data class Error(val message: String) : ResetPasswordState()
}

@HiltViewModel
class ResetPasswordViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow<ResetPasswordState>(ResetPasswordState.Idle)
    val state = _state.asStateFlow()

    fun resetPassword(email: String, otp: String, newPassword: String, confirmPassword: String) {
        if (otp.length != 6) {
            _state.value = ResetPasswordState.Error("Please enter a valid 6-digit OTP")
            return
        }
        if (newPassword.length < 6) {
            _state.value = ResetPasswordState.Error("Password must be at least 6 characters")
            return
        }
        if (newPassword != confirmPassword) {
            _state.value = ResetPasswordState.Error("Passwords do not match")
            return
        }

        viewModelScope.launch {
            _state.value = ResetPasswordState.Loading
            if (userRepository.verifyOtp(email, otp)) {
                userRepository.updatePassword(email, newPassword)
                _state.value = ResetPasswordState.Success
            } else {
                _state.value = ResetPasswordState.Error("Invalid OTP")
            }
        }
    }
}
