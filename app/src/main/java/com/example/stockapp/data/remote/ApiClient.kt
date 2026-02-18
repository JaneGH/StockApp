package com.example.stockapp.data.remote

import android.util.Log
import com.example.stockapp.domain.StockPrice
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import org.json.JSONObject

class ApiClient {

    private val client = OkHttpClient()
    private var socket: WebSocket? = null

    fun connect(
        apiKey: String,
        symbol: String,
        onPrice: (StockPrice) -> Unit
    ) {
        val request = Request.Builder()
            .url("wss://ws.twelvedata.com/v1/quotes/price?apikey=$apiKey")
            .build()


        socket = client.newWebSocket(request, object : WebSocketListener() {

            override fun onOpen(webSocket: WebSocket, response: Response) {
                val msg = JSONObject()
                msg.put("action", "subscribe")
                msg.put("params", JSONObject().put("symbols", symbol))
                webSocket.send(msg.toString())
            }

            override fun onMessage(webSocket: WebSocket, text: String) {
                val json = JSONObject(text)

                if (json.optString("event") == "price") {
                    val price = json.optString("price")
                    val symbol = json.optString("symbol")

                    if (price.isNotEmpty()) {
                        onPrice(StockPrice(symbol, price))
                    }
                }
            }

            override fun onFailure(
                webSocket: WebSocket,
                t: Throwable,
                response: Response?
            ) {
                t.printStackTrace()
            }

        })
    }

    fun disconnect() {
        socket?.close(1000, null)
        socket = null
    }
}
