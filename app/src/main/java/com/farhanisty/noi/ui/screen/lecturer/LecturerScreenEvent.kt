package com.farhanisty.noi.ui.screen.lecturer

sealed class LecturerScreenEvent {
    data class onSearchQueryChanged(val query: String): LecturerScreenEvent()
    data class onActiveFilterChanged(val activeFilter: FilterLecturerOptions): LecturerScreenEvent()
    data class setDrawerStatus(val status: Boolean): LecturerScreenEvent()
    object LoadLecturers: LecturerScreenEvent()
}