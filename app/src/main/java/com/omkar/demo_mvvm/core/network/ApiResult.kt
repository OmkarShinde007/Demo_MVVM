package com.omkar.demo_mvvm.core.network

sealed class ApiResult<out T> {

    data class Success<T>(val data: T) : ApiResult<T>()

    data class Failure(val errorMessage: String) : ApiResult<Nothing>()

}