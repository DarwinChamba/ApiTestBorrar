package com.example.apitestborrar.ui.viewmodel

import android.R
import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apitestborrar.model.Book
import com.example.apitestborrar.model.BookDTO
import com.example.apitestborrar.model.toBookDTO
import com.example.apitestborrar.util.ApiState
import com.example.apitestborrar.util.RetrofitInstance
import com.example.apitestborrar.util.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.net.URI

class ApiViewModel : ViewModel() {
    private val _listBooks = MutableStateFlow<ApiState<List<BookDTO>>>(ApiState.Idle)
    val books: StateFlow<ApiState<List<BookDTO>>> get() = _listBooks
    private val _byteArray = MutableStateFlow<ByteArray?>(null)
    val byteArray: StateFlow<ByteArray?> get() = _byteArray
    private val _book = MutableStateFlow(Book())
    val book: StateFlow<Book> get() = _book

    private val _resultInsert = MutableStateFlow<ApiState<String>>(ApiState.Idle)
    val resultInsert: StateFlow<ApiState<String>> get() = _resultInsert


    init {
        getAllBooks()
    }

    fun uriToByteArray(context: Context, uri: Uri) {
        _byteArray.value = context.contentResolver.openInputStream(uri)?.use {
            it.readBytes()
        }
    }

    fun getAllBooks() {
        _listBooks.value = ApiState.Loading
        viewModelScope.launch {
            try {
                _listBooks.value = ApiState.Success(
                    RetrofitInstance.getApiService()
                        .getBooks().result
                )
            } catch (e: Exception) {
                _listBooks.value = ApiState.Error(e.message.toString())
            }

        }
    }

    fun setName(name: String) {
        _book.update {
            it.copy(name = name)
        }
    }

    fun setPage(page: String) {
        _book.update {
            it.copy(page = page)
        }
    }

    suspend fun setImage() {

        try {
            _byteArray.value?.let { byteArray ->
                val path = "${System.currentTimeMillis()}.jpg"
                SupabaseClient.supbaseClient.storage.from("images").upload(
                    path = path,
                    data = byteArray
                )
                val image = SupabaseClient.supbaseClient.storage.from("images")
                    .publicUrl(path)
                _book.update {
                    it.copy(image = image)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }


    }

    fun insertBook() {

        _resultInsert.value = ApiState.Loading
        viewModelScope.launch {
            try {
                setImage()
                 RetrofitInstance.getApiService()
                    .insertBook(_book.value.toBookDTO()).result
                _resultInsert.value = ApiState.Success("Libro guardado")
            } catch (e: Exception) {
                _resultInsert.value = ApiState.Error(e.message.toString())
            }


        }
    }

    fun reset(){
        _byteArray.value = null
        _resultInsert.value= ApiState.Idle
    }
}