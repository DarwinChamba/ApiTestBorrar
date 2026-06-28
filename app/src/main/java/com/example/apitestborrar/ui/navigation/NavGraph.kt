package com.example.apitestborrar.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.apitestborrar.ui.screen.AddBook
import com.example.apitestborrar.ui.screen.ListBook
import com.example.apitestborrar.ui.viewmodel.ApiViewModel

@Composable
fun NavGraph(apiViewModel: ApiViewModel = viewModel()) {
    val navCoontroller = rememberNavController()
    NavHost(
        navCoontroller,
        startDestination = "list"
    ) {
        composable("add") {
            AddBook(apiViewModel) {
                navCoontroller.navigate("list")
            }
        }
        composable("list") {
            ListBook(apiViewModel){
                navCoontroller.navigate("add")
            }
        }
    }
}