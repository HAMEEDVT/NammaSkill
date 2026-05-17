package com.nammaskill.app.ui.applications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.remote.dto.ApplicationDto
import com.nammaskill.app.data.repository.ApplicationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ApplicationsState {
    object Loading : ApplicationsState()
    data class Success(val applications: List<ApplicationDto>) : ApplicationsState()
    data class Error(val message: String) : ApplicationsState()
}

sealed class ApplicationDetailsState {
    object Loading : ApplicationDetailsState()
    data class Success(val application: ApplicationDto) : ApplicationDetailsState()
    data class Error(val message: String) : ApplicationDetailsState()
}

@HiltViewModel
class ApplicationViewModel @Inject constructor(
    private val repository: ApplicationRepository
) : ViewModel() {

    private val _applicationsState = MutableStateFlow<ApplicationsState>(ApplicationsState.Loading)
    val applicationsState = _applicationsState.asStateFlow()

    private val _detailsState = MutableStateFlow<ApplicationDetailsState>(ApplicationDetailsState.Loading)
    val detailsState = _detailsState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedFilter = MutableStateFlow("All")
    val selectedFilter = _selectedFilter.asStateFlow()

    init {
        loadApplications()
    }

    fun loadApplications() {
        viewModelScope.launch {
            _applicationsState.value = ApplicationsState.Loading
            repository.refreshApplications()
            
            repository.getApplicationsFromDb()
                .combine(_searchQuery) { apps, query ->
                    apps.filter { 
                        it.courseTitle.contains(query, ignoreCase = true) ||
                        it.applicationId.contains(query, ignoreCase = true) ||
                        it.skillCenter.contains(query, ignoreCase = true) ||
                        it.district.contains(query, ignoreCase = true)
                    }
                }
                .combine(_selectedFilter) { apps, filter ->
                    if (filter == "All") apps else apps.filter { it.status.equals(filter, ignoreCase = true) }
                }
                .collect { filteredApps ->
                    _applicationsState.value = ApplicationsState.Success(filteredApps)
                }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onFilterChanged(filter: String) {
        _selectedFilter.value = filter
    }

    fun loadApplicationDetails(id: Int) {
        viewModelScope.launch {
            _detailsState.value = ApplicationDetailsState.Loading
            repository.getApplicationById(id)
                .onSuccess { app ->
                    _detailsState.value = ApplicationDetailsState.Success(app)
                }
                .onFailure { error ->
                    _detailsState.value = ApplicationDetailsState.Error(error.message ?: "Failed to load details")
                }
        }
    }
}
