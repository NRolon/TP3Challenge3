package com.example.challenge3.data.repository

import com.example.challenge3.data.api.RetrofitClient
import com.example.challenge3.data.model.Quote

class QuoteRepository {
    private val apiService = RetrofitClient.quoteApiService
    private val apiKey = "NVXA/a0F2i3e3JnHZ0bH+A==d3jIuLzB9x882Oez"

    suspend fun getRandomQuote(): Result<Quote> {
        return try {
            val quotes = apiService.getRandomQuote(apiKey)
            if (quotes.isNotEmpty()) {
                Result.success(quotes[0])
            } else {
                Result.failure(Exception("No se encontraron frases"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
