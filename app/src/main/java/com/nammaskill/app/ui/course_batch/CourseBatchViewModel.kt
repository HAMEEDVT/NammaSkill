package com.nammaskill.app.ui.course_batch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.model.CourseBatch
import com.nammaskill.app.data.repository.CourseBatchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class CourseBatchUiState {
    object Loading : CourseBatchUiState()
    data class Success(val batches: List<CourseBatch>) : CourseBatchUiState()
    data class Error(val message: String) : CourseBatchUiState()
}

@HiltViewModel
class CourseBatchViewModel @Inject constructor(
    private val repository: CourseBatchRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _uiState = MutableStateFlow<CourseBatchUiState>(CourseBatchUiState.Loading)
    val uiState: StateFlow<CourseBatchUiState> = combine(
        repository.getCourseBatches(),
        _searchQuery,
        _selectedCategory
    ) { batches, query, category ->
        val filtered = batches.filter { batch ->
            val matchesQuery = batch.courseName.contains(query, ignoreCase = true) ||
                    batch.district.contains(query, ignoreCase = true) ||
                    batch.skillCenterName.contains(query, ignoreCase = true) ||
                    batch.category.contains(query, ignoreCase = true)
            
            val matchesCategory = category == "All" || batch.category == category
            
            matchesQuery && matchesCategory
        }
        CourseBatchUiState.Success(filtered) as CourseBatchUiState
    }.catch { e ->
        emit(CourseBatchUiState.Error(e.message ?: "An unknown error occurred"))
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CourseBatchUiState.Loading
    )

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onCategorySelected(category: String) {
        _selectedCategory.value = category
    }

    fun applyForBatch(batchId: String) {
        viewModelScope.launch {
            repository.applyForBatch(batchId)
        }
    }
}
