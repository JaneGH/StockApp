package com.example.stockapp.domain
import com.example.stockapp.domain.StockPrice

interface StockRepository {
    fun startStreaming(
        apiKey: String,
        symbol: String,
        onPriceUpdate: (StockPrice) -> Unit
    )

    fun stopStreaming()
}