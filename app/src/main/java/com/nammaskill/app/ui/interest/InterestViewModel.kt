package com.nammaskill.app.ui.interest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.local.InterestedCandidateEntity
import com.nammaskill.app.data.repository.InterestRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class InterestState {
    object Idle : InterestState()
    object Loading : InterestState()
    data class Success(val message: String) : InterestState()
    data class Error(val message: String) : InterestState()
}

@HiltViewModel
class InterestViewModel @Inject constructor(
    private val repository: InterestRepository
) : ViewModel() {

    private val _state = MutableStateFlow<InterestState>(InterestState.Idle)
    val state: StateFlow<InterestState> = _state

    val interestHistory: StateFlow<List<InterestedCandidateEntity>> = repository.getAllInterests()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun submitInterest(courseName: String, skillCenter: String) {
        viewModelScope.launch {
            _state.value = InterestState.Loading
            repository.submitInterest(courseName, skillCenter)
                .onSuccess {
                    _state.value = InterestState.Success(it)
                }
                .onFailure {
                    _state.value = InterestState.Error(it.message ?: "Something went wrong")
                }
        }
    }

    fun resetState() {
        _state.value = InterestState.Idle
    }
}
