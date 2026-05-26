package com.example.shared.utils

sealed class ResponseResult<T> {
    class Success<T>(val data: T) : ResponseResult<T>()
    class Error<T>(val error: Throwable?, val data: ErrorData?) : ResponseResult<T>()
}

data class ErrorData(
    val code: Int,
    val body: String,
    val message: String = "",
)
