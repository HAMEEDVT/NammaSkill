package com.nammaskill.app.ui.courses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.local.CourseEntity
import com.nammaskill.app.data.repository.CourseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class CourseListState {
    object Loading : CourseListState()
    data class Success(val courses: List<CourseEntity>) : CourseListState()
    data class Error(val message: String) : CourseListState()
}

@HiltViewModel
class CourseViewModel @Inject constructor(
    private val repository: CourseRepository,
    savedStateHandle: androidx.lifecycle.SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow<CourseListState>(CourseListState.Loading)
    val state: StateFlow<CourseListState> = _state.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val initialCategory = savedStateHandle.get<String>("category") ?: "All"
    private val _selectedCategory = MutableStateFlow(initialCategory)
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _isSavedOnly = MutableStateFlow(false)
    val isSavedOnly: StateFlow<Boolean> = _isSavedOnly.asStateFlow()

    private val allCourses = repository.getAllCourses()

    init {
        refresh()
        observeCourses()
    }

    fun setSavedOnly(isSavedOnly: Boolean) {
        _isSavedOnly.value = isSavedOnly
    }

    private fun observeCourses() {
        combine(allCourses, _searchQuery, _selectedCategory, _isSavedOnly) { courses, query, category, isSavedOnly ->
            courses.filter { course ->
                val matchesQuery = course.title.contains(query, ignoreCase = true) ||
                        course.district.contains(query, ignoreCase = true) ||
                        course.category.contains(query, ignoreCase = true)
                val matchesCategory = category == "All" || course.category == category
                val matchesSaved = !isSavedOnly || course.isSaved
                matchesQuery && matchesCategory && matchesSaved
            }
        }.onEach { filteredCourses ->
            _state.value = CourseListState.Success(filteredCourses)
        }.launchIn(viewModelScope)
    }

    fun toggleSaveCourse(courseId: Int, isSaved: Boolean) {
        viewModelScope.launch {
            repository.toggleSaveCourse(courseId, isSaved)
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            repository.refreshCourses()
            _isRefreshing.value = false
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onCategorySelect(category: String) {
        _selectedCategory.value = category
    }
}
