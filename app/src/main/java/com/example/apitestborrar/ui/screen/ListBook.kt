package com.example.apitestborrar.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.apitestborrar.ui.components.BookCard
import com.example.apitestborrar.ui.components.FloatingAction
import com.example.apitestborrar.ui.viewmodel.ApiViewModel
import com.example.apitestborrar.util.ApiState


@Composable
fun ListBook(apiViewModel: ApiViewModel,navigate:()->Unit) {
    val books by apiViewModel.books.collectAsState()
    Scaffold(
        floatingActionButton = {
            FloatingAction (onClick =navigate )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            when (val result = books) {
                is ApiState.Error -> {}
                ApiState.Idle -> {}
                ApiState.Loading -> {
                    CircularProgressIndicator()
                }

                is ApiState.Success -> {
                    LazyColumn {
                        items(result.data) { book ->
                            BookCard(book)
                        }
                    }
                }
            }
        }
    }
}