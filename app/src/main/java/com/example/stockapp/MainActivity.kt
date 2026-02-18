package com.example.stockapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.stockapp.ui.theme.StockAppTheme
import com.example.stockapp.view.StockViewModel
import kotlin.getValue
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle


class MainActivity : ComponentActivity() {
    private val viewModel: StockViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StockAppTheme {
                  StockScreen(viewModel)
            }
        }
    }
}

@Composable
fun StockScreen(viewModel: StockViewModel) {

    val price by viewModel.stockPrice.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.startSocket(
            apiKey = Constants.API_KEY,
            symbol = "AAPL"
        )
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Card {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("AAPL", fontSize = 20.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = price,
                    fontSize = 32.sp
                )
            }
        }
    }
}

