package com.example.apitestborrar


import com.example.apitestborrar.model.Book
import com.example.apitestborrar.model.BookDTO
import com.example.apitestborrar.model.BookResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("books")
    suspend fun  getBooks(): BookResponse<List<BookDTO>>

    @POST("books")
    suspend fun insertBook(@Body book: BookDTO): BookResponse<BookDTO>




}