package com.nammaskill.app.ui.course_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.remote.dto.CourseDetailsDto
import com.nammaskill.app.data.repository.CourseDetailsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class CourseDetailsState {
    object Loading : CourseDetailsState()
    data class Success(val details: CourseDetailsDto) : CourseDetailsState()
    data class Error(val message: String) : CourseDetailsState()
}

@HiltViewModel
class CourseDetailsViewModel @Inject constructor(
    private val repository: CourseDetailsRepository
) : ViewModel() {

    private val _state = MutableStateFlow<CourseDetailsState>(CourseDetailsState.Loading)
    val state = _state.asStateFlow()

    fun loadCourseDetails(id: Int) {
        viewModelScope.launch {
            _state.value = CourseDetailsState.Loading
            repository.getCourseDetails(id)
                .onSuccess { details ->
                    _state.value = CourseDetailsState.Success(details)
                }
                .onFailure { error ->
                    _state.value = CourseDetailsState.Error(error.message ?: "Failed to load details")
                }
        }
    }
}
