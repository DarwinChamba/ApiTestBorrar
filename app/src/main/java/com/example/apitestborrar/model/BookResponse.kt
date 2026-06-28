package com.example.apitestborrar.model

data class BookResponse<T>(
    val message: String,
    val result: T,
    val status: String
)