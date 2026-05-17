package com.nammaskill.app.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.local.UserEntity
import com.nammaskill.app.data.repository.ProfileRepository
import com.nammaskill.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ProfileState {
    object Loading : ProfileState()
    data class Success(val user: UserEntity) : ProfileState()
    data class Error(val message: String) : ProfileState()
}

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: ProfileRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _isLogoutSuccess = MutableStateFlow(false)
    val isLogoutSuccess = _isLogoutSuccess.asStateFlow()

    val state: StateFlow<ProfileState> = userRepository.currentUser
        .map { user ->
            if (user != null) ProfileState.Success(user)
            else ProfileState.Loading
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ProfileState.Loading
        )

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            repository.getProfile()
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
            _isLogoutSuccess.value = true
        }
    }

    fun updateProfile(user: UserEntity) {
        viewModelScope.launch {
            repository.updateProfile(user)
        }
    }

    fun updateEducation(qualification: String, college: String, year: String, percentage: String) {
        viewModelScope.launch {
            userRepository.getLoggedInUser()?.let { user ->
                val updatedUser = user.copy(
                    qualification = qualification,
                    collegeName = college,
                    passingYear = year,
                    percentage = percentage
                )
                repository.updateProfile(updatedUser)
            }
        }
    }

    fun updateProfileImage(uri: String) {
        viewModelScope.launch {
            userRepository.getLoggedInUser()?.let { user ->
                val updatedUser = user.copy(profileImage = uri)
                repository.updateProfile(updatedUser)
            }
        }
    }
}
