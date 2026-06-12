package com.omkar.demo_mvvm.core

sealed class UiState<out T> {

    object Loading : UiState<Nothing>()

    data class Success<T>(val result: T) : UiState<T>()

    data class Failure(val errorMessage: String) : UiState<Nothing>()

}