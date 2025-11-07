package com.example.challenge3.data.api

import com.example.challenge3.data.model.Quote
import retrofit2.http.GET
import retrofit2.http.Header

interface QuoteApiService {
    @GET("v1/quotes")
    suspend fun getRandomQuote(
        @Header("X-Api-Key") apiKey: String
    ): List<Quote>
}
