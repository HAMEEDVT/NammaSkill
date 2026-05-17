package com.nammaskill.app.ui.screens.otplogin

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit
import javax.inject.Inject

sealed class OtpLoginState {
    object Idle : OtpLoginState()
    object Loading : OtpLoginState()
    object CodeSent : OtpLoginState()
    object Success : OtpLoginState()
    data class Error(val message: String) : OtpLoginState()
}

@HiltViewModel
class OtpLoginViewModel @Inject constructor(
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _state = MutableStateFlow<OtpLoginState>(OtpLoginState.Idle)
    val state = _state.asStateFlow()

    private var verificationId: String? = null

    fun sendOtp(phoneNumber: String, activity: Activity) {
        if (phoneNumber.isBlank()) {
            _state.value = OtpLoginState.Error("Please enter phone number")
            return
        }

        _state.value = OtpLoginState.Loading

        val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                signInWithPhoneAuthCredential(credential)
            }

            override fun onVerificationFailed(e: FirebaseException) {
                _state.value = OtpLoginState.Error(e.localizedMessage ?: "Verification failed")
            }

            override fun onCodeSent(
                verificationId: String,
                token: PhoneAuthProvider.ForceResendingToken
            ) {
                this@OtpLoginViewModel.verificationId = verificationId
                _state.value = OtpLoginState.CodeSent
            }
        }

        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()
        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    fun verifyOtp(otp: String) {
        if (otp.isBlank() || verificationId == null) {
            _state.value = OtpLoginState.Error("Invalid OTP or session")
            return
        }

        _state.value = OtpLoginState.Loading
        val credential = PhoneAuthProvider.getCredential(verificationId!!, otp)
        signInWithPhoneAuthCredential(credential)
    }

    private fun signInWithPhoneAuthCredential(credential: PhoneAuthCredential) {
        auth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _state.value = OtpLoginState.Success
                } else {
                    _state.value = OtpLoginState.Error(task.exception?.localizedMessage ?: "Login failed")
                }
            }
    }
}
