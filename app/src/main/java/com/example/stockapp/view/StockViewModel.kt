package com.example.stockapp.view
import androidx.lifecycle.ViewModel
import com.example.stockapp.data.StockRepositoryImpl
import com.example.stockapp.data.remote.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class StockViewModel : ViewModel() {

    private val repository = StockRepositoryImpl(
        apiClient = ApiClient()
    )

    private val _stockPrice = MutableStateFlow(value = "")
    val stockPrice: StateFlow<String> = _stockPrice

    fun startSocket(apiKey: String, symbol: String) {
        repository.startStreaming(apiKey, symbol) {
            _stockPrice.value = it.price
        }
    }

    override fun onCleared() {
        super.onCleared()
        repository.stopStreaming()
    }
}
