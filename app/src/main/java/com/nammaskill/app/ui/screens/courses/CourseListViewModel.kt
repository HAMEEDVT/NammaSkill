package com.nammaskill.app.ui.screens.courses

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
class CourseListViewModel @Inject constructor(
    private val repository: CourseRepository
) : ViewModel() {

    private val _state = MutableStateFlow<CourseListState>(CourseListState.Loading)
    val state: StateFlow<CourseListState> = _state.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory = _selectedCategory.asStateFlow()

    val categories = listOf("All", "Automotive", "IT", "Agriculture", "Electrical", "Nursing")

    init {
        observeCourses()
        refreshCourses()
    }

    private fun observeCourses() {
        combine(
            repository.getAllCourses(),
            _searchQuery,
            _selectedCategory
        ) { courses, query, category ->
            val categoryQuery = if (category == "All") null else category
            val sQuery = query.ifBlank { null }

            courses.filter {
                (categoryQuery == null || it.category == categoryQuery) &&
                        (sQuery == null || it.title.contains(sQuery, ignoreCase = true) || it.district.contains(sQuery, ignoreCase = true))
            }
        }.onEach { filteredList ->
            _state.value = CourseListState.Success(filteredList)
        }.launchIn(viewModelScope)
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onCategorySelected(category: String) {
        _selectedCategory.value = category
    }

    fun refreshCourses() {
        viewModelScope.launch {
            _state.value = CourseListState.Loading
            repository.refreshCourses().onFailure { error ->
                _state.value = CourseListState.Error(error.message ?: "Failed to refresh courses")
            }
        }
    }


    fun applyCourse(courseId: Int) {
        // Handled in repository: apply course logic
    }
}
