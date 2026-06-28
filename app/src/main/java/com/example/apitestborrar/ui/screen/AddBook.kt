package com.example.apitestborrar.ui.screen


import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.apitestborrar.ui.components.ButtonUi
import com.example.apitestborrar.ui.components.DialogResult
import com.example.apitestborrar.ui.components.FloatingAction
import com.example.apitestborrar.ui.components.SelectImage
import com.example.apitestborrar.ui.components.SpacerUi
import com.example.apitestborrar.ui.components.TextFieldUi
import com.example.apitestborrar.ui.viewmodel.ApiViewModel

@Composable
fun AddBook(apiViewModel: ApiViewModel, navigate: () -> Unit) {
    val book by apiViewModel.book.collectAsState()
    val context= LocalContext.current
    val byteArray by apiViewModel.byteArray.collectAsState()
    val result by apiViewModel.resultInsert.collectAsState()
    DialogResult(result){apiViewModel.reset()}

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) {uri->
        uri?.let {
            apiViewModel.uriToByteArray(context,it)
        }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 30.dp, horizontal = 20.dp),

    ) {
        Text("Ingresar Productos")
        TextFieldUi(book.name, KeyboardType.Text,"Nombre del libro") {
            apiViewModel.setName(it)
        }
        TextFieldUi(book.page,
            KeyboardType.Number,
            "Número de hojas") {
            apiViewModel.setPage(it)
        }
        SelectImage(byteArray) {launcher.launch("image/*")  }
        SpacerUi(5)
        ButtonUi {
            apiViewModel.insertBook()
            navigate()
            apiViewModel.getAllBooks()
        }
    }
}
