package com.example.stockapp.data.model

import com.google.gson.annotations.SerializedName


data class StockResponse(
    @SerializedName("Global Quote")
    val quote: GlobalQuote
)

data class GlobalQuote(
    @SerializedName("05. price")
    val price: String
)
