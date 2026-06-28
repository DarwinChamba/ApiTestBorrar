package com.example.apitestborrar.model

data class Book (
    val name: String="",
    val image:String="",
    val page: String=""
)

fun Book.toBookDTO(): BookDTO{
    return BookDTO(
        id = 0,
        name = name,
        image =  image,
        page = page.toInt()
    )
}