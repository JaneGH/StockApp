package com.example.stockapp.data

import com.example.stockapp.data.remote.ApiClient
import com.example.stockapp.domain.StockPrice
import com.example.stockapp.domain.StockRepository

class StockRepositoryImpl(
    private val apiClient: ApiClient
) : StockRepository {

    override fun startStreaming(
        apiKey: String,
        symbol: String,
        onPriceUpdate: (StockPrice) -> Unit
    ) {
        apiClient.connect(apiKey, symbol, onPriceUpdate)
    }

    override fun stopStreaming() {
        apiClient.disconnect()
    }
}
