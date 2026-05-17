package com.nammaskill.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.local.UserEntity
import com.nammaskill.app.data.repository.CourseRepository
import com.nammaskill.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val courseRepository: CourseRepository
) : ViewModel() {
    private val _courseList = MutableStateFlow<List<String>>(emptyList())
    val courseList: StateFlow<List<String>> = _courseList

    private val _currentUser = MutableStateFlow<UserEntity?>(null)
    val currentUser: StateFlow<UserEntity?> = _currentUser

    val savedCoursesCount: StateFlow<Int> = courseRepository.getSavedCourses()
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    init {
        loadCourses()
        loadCurrentUser()
    }

    private fun loadCurrentUser() {
        viewModelScope.launch {
            _currentUser.value = userRepository.getLoggedInUser()
        }
    }

    fun logout() {
        viewModelScope.launch {
            userRepository.logout()
        }
    }

    private fun loadCourses() {
        _courseList.value = listOf(
            "Automotive Repair",
            "Web Development",
            "Agriculture Management",
            "Electrical Wireman"
        )
    }
}
