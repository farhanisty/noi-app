package com.farhanisty.noi.ui.screen.subject

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SubjectViewModel: ViewModel() {
    private val _state = MutableStateFlow(SubjectScreenState(emptyList()))
    val state: StateFlow<SubjectScreenState> = _state.asStateFlow()
}