package com.example.socialdemoapp.ui.common

sealed interface UiState<out T> {
    object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error<Nothing>(val message: String) : UiState<Nothing>
}