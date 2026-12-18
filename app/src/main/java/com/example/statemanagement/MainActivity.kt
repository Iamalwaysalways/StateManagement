package com.example.statemanagement

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.statemanagement.ui.theme.StateManagementTheme
import org.w3c.dom.Text

sealed interface UiState {
    object Nothing : UiState
    object Loading : UiState
    data class Error(val errorMessage: String) : UiState
    data class Success(val products: List<String>) : UiState
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                Greeting(

                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}


@Composable
fun Greeting(modifier: Modifier = Modifier) {
    val uiState: MutableState<UiState> = remember { mutableStateOf(UiState.Nothing) }
    Column(
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        when (uiState.value) {
            is UiState.Loading -> {
                Text("Loading")
            }

            is UiState.Error -> {
                Text("Error happened: ${uiState.value}")
            }

            is UiState.Success -> {
                LazyColumn(modifier = Modifier.padding(horizontal = 20.dp)) {
                    items((uiState.value as UiState.Success).products) { product ->
                        ProductCard(product)
                    }
                }
            }

            UiState.Nothing -> Spacer(modifier = Modifier.height(20.dp))
        }

        Row(modifier = Modifier.padding(horizontal = 20.dp)) {

            Button(onClick = {
                uiState.value = UiState.Loading
            }, modifier = Modifier.weight(1f)) {
                Text("Load")
            }

            Spacer(modifier = Modifier.width(30.dp))

            Button(onClick = {
                uiState.value = UiState.Error("Network failed")
            }, modifier = Modifier.weight(1f)) {
                Text("Error")
            }

            Spacer(modifier = Modifier.width(30.dp))

            Button(onClick = {
                uiState.value = UiState.Success(listOf("Product 1", "Product 2"))
            }, modifier = Modifier.weight(1f)) {
                Text("Success")
            }
        }
    }
}

@Composable
fun ProductCard(product: String) {
    Card(modifier = Modifier
        .padding(bottom = 10.dp)
        .fillMaxWidth()) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                Icons.Default.Info,
                contentDescription = "",
                modifier = Modifier
                    .width(100.dp)
                    .height(100.dp)
            )
            Text(product, modifier = Modifier.padding(10.dp), fontWeight = FontWeight.Medium)
        }
    }

}