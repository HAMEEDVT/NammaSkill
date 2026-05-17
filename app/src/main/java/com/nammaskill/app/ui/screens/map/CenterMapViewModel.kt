package com.nammaskill.app.ui.screens.map

import android.annotation.SuppressLint
import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.maps.model.LatLng
import com.nammaskill.app.data.remote.dto.SkillCenterDto
import com.nammaskill.app.data.repository.CenterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MapState(
    val centers: List<SkillCenterDto> = emptyList(),
    val filteredCenters: List<SkillCenterDto> = emptyList(),
    val userLocation: LatLng? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val selectedFilter: String = "All"
)

@HiltViewModel
class CenterMapViewModel @Inject constructor(
    private val repository: CenterRepository,
    private val fusedLocationClient: FusedLocationProviderClient
) : ViewModel() {

    private val _state = MutableStateFlow(MapState())
    val state = _state.asStateFlow()

    init {
        loadCenters()
        getCurrentLocation()
    }

    fun loadCenters() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            repository.getSkillCenters()
                .onSuccess { centers ->
                    _state.update { it.copy(
                        centers = centers,
                        filteredCenters = centers,
                        isLoading = false
                    ) }
                    applyFilters()
                }
                .onFailure { error ->
                    _state.update { it.copy(
                        error = error.message ?: "Failed to load centers",
                        isLoading = false
                    ) }
                }
        }
    }

    @SuppressLint("MissingPermission")
    fun getCurrentLocation() {
        fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
            location?.let {
                val latLng = LatLng(it.latitude, it.longitude)
                _state.update { s -> s.copy(userLocation = latLng) }
                sortCentersByDistance(it)
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _state.update { it.copy(searchQuery = query) }
        applyFilters()
    }

    fun onFilterChange(filter: String) {
        _state.update { it.copy(selectedFilter = filter) }
        applyFilters()
    }

    private fun applyFilters() {
        val currentQuery = _state.value.searchQuery
        val currentFilter = _state.value.selectedFilter
        
        val filtered = _state.value.centers.filter { center ->
            val matchesSearch = center.name.contains(currentQuery, ignoreCase = true) ||
                    center.district.contains(currentQuery, ignoreCase = true) ||
                    center.courses.any { it.contains(currentQuery, ignoreCase = true) }
            
            val matchesFilter = currentFilter == "All" || 
                    center.courses.any { it.equals(currentFilter, ignoreCase = true) }
            
            matchesSearch && matchesFilter
        }
        _state.update { it.copy(filteredCenters = filtered) }
    }

    private fun sortCentersByDistance(userLoc: Location) {
        val sorted = _state.value.filteredCenters.sortedBy { center ->
            val results = FloatArray(1)
            Location.distanceBetween(
                userLoc.latitude, userLoc.longitude,
                center.latitude, center.longitude,
                results
            )
            results[0]
        }
        _state.update { it.copy(filteredCenters = sorted) }
    }
}
