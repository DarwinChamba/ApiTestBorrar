package com.example.apitestborrar.util

import com.google.android.gms.common.api.Api

sealed class ApiState<out T> {
    object Idle: ApiState<Nothing>()
    object Loading: ApiState<Nothing>()
    data class Error(val message: String): ApiState<Nothing>()
    data class Success<T>(val data:T): ApiState<T>()
}