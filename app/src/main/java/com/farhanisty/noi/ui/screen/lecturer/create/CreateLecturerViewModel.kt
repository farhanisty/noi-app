package com.farhanisty.noi.ui.screen.lecturer.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farhanisty.noi.domain.repositories.lecturer.LecturerRepository
import com.farhanisty.noi.model.LecturerModel
import com.farhanisty.noi.ui.core.SubmitFormState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateLecturerViewModel(
    private val lecturerRepository: LecturerRepository
): ViewModel() {
    private val _state = MutableStateFlow<CreateLecturerState>(CreateLecturerState())
    val state: StateFlow<CreateLecturerState> = _state.asStateFlow()

    fun onEvent(createLecturerScreenEvent: CreateLecturerScreenEvent) {
        when(createLecturerScreenEvent) {
            is CreateLecturerScreenEvent.OnNameInputChanged -> {
                _state.update {
                    it.copy(
                        nameInput = createLecturerScreenEvent.input
                    )
                }
            }
            is CreateLecturerScreenEvent.OnNipInputChanged -> {
                _state.update {
                    it.copy(
                        nipInput = createLecturerScreenEvent.input
                    )
                }
            }
            CreateLecturerScreenEvent.OnSubmitButtonClicked -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            submitState = SubmitFormState.Loading
                        )
                    }

                    try {
                        val insertedLecturer = lecturerRepository.insert(
                            LecturerModel(
                                id = "",
                                name = _state.value.nameInput,
                                nip = _state.value.nipInput
                            )
                        )

                        if(insertedLecturer != null) {
                            _state.update {
                                it.copy(
                                    submitState = SubmitFormState.Success(insertedLecturer)
                                )
                            }
                        } else {
                            throw Exception("Gagal menambahkan dosen")
                        }

                    } catch(e: Exception) {
                        _state.update {
                            it.copy(
                                submitState = SubmitFormState.Error(e.message.toString())
                            )
                        }
                    }
                }
            }
        }
    }
}