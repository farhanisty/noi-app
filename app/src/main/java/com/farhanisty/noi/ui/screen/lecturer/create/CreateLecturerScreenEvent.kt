package com.farhanisty.noi.ui.screen.lecturer.create

sealed class CreateLecturerScreenEvent {
    object OnSubmitButtonClicked: CreateLecturerScreenEvent()
    data class OnNameInputChanged(val input: String): CreateLecturerScreenEvent()
    data class OnNipInputChanged(val input: String): CreateLecturerScreenEvent()
}