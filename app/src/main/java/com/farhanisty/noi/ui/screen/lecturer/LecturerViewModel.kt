package com.farhanisty.noi.ui.screen.lecturer

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farhanisty.noi.domain.repositories.lecturer.LecturerRepository
import com.farhanisty.noi.domain.usecase.FilterLecturerUseCase
import com.farhanisty.noi.ui.core.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LecturerViewModel(
    val lecturerRepository: LecturerRepository,
    val filterLecturerUseCase: FilterLecturerUseCase
): ViewModel() {
    private val _state = MutableStateFlow(lecturerScreenState)
    val state: StateFlow<LecturerScreenState> = _state.asStateFlow()

    fun onEvent(lecturerScreenEvent: LecturerScreenEvent) {
        when(lecturerScreenEvent) {
            is LecturerScreenEvent.onSearchQueryChanged -> {
                _state.update { currentState ->
                    currentState.copy(
                        searchQuery = lecturerScreenEvent.query,
                        visibleLecturers = filterLecturerUseCase.execute(
                            currentState.lecturers,
                            lecturerScreenEvent.query,
                            currentState.activeFilter
                        )
                    )
                }
            }

            is LecturerScreenEvent.onActiveFilterChanged -> {
                _state.update { currentState ->
                    currentState.copy(
                        activeFilter = lecturerScreenEvent.activeFilter,
                        visibleLecturers = filterLecturerUseCase.execute(
                            currentState.lecturers,
                            currentState.searchQuery,
                            lecturerScreenEvent.activeFilter
                        )
                    )
                }
            }

            is LecturerScreenEvent.setDrawerStatus -> {
                _state.update {
                    it.copy(
                        isDrawerOpen = true
                    )
                }
            }

            LecturerScreenEvent.LoadLecturers -> {
                viewModelScope.launch {
                    try {
                        val data = lecturerRepository.getLecturers()

                        _state.update {
                            it.copy(
                                uiState = UiState.Success(data),
                                lecturers = data,
                                visibleLecturers = data
                            )
                        }
                    } catch (e: Exception) {
                        _state.update {
                            it.copy(
                                uiState = UiState.Error(e.message)
                            )
                        }
                    }
                }
            }
        }
    }
}