package com.farhanisty.noi.ui.core

sealed class SubmitFormState<out T> {
    data object Idle: SubmitFormState<Nothing>()
    data object Loading: SubmitFormState<Nothing>()
    data class Success<T>(val data: T): SubmitFormState<T>()
    data class Error(val message: String): SubmitFormState<Nothing>()
}