package com.example.challenge3.data.model

import com.google.gson.annotations.SerializedName

data class Quote(
    @SerializedName("quote")
    val quote: String,
    @SerializedName("author")
    val author: String,
    @SerializedName("category")
    val category: String
)
