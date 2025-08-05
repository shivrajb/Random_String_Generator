package com.shiv.randomstringgenerator.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shiv.randomstringgenerator.domain.model.RandomString
import com.shiv.randomstringgenerator.domain.usecase.DeleteAllStringsUseCase
import com.shiv.randomstringgenerator.domain.usecase.DeleteStringUseCase
import com.shiv.randomstringgenerator.domain.usecase.FetchRandomStringUseCase
import com.shiv.randomstringgenerator.domain.usecase.GetGeneratedStringsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RandomStringViewModel(
    private val fetchUseCase: FetchRandomStringUseCase,
    private val getAllUseCase: GetGeneratedStringsUseCase,
    private val deleteUseCase: DeleteStringUseCase,
    private val deleteAllUseCase: DeleteAllStringsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(RandomStringUiState())
    val uiState: StateFlow<RandomStringUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getAllUseCase().collect {
                _uiState.update { state -> state.copy(strings = it) }
            }
        }
    }

    fun fetchRandomString(length: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = fetchUseCase(length)
            _uiState.update {
                it.copy(
                    isLoading = false,
                    errorMessage = result.exceptionOrNull()?.message
                )
            }
        }
    }

    fun deleteString(item: RandomString) = viewModelScope.launch {
        deleteUseCase(item)
    }

    fun deleteAllStrings() = viewModelScope.launch {
        deleteAllUseCase()
    }
}

data class RandomStringUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val strings: List<RandomString> = emptyList()
)
