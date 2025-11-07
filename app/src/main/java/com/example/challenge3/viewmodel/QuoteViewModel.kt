package com.example.challenge3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.challenge3.data.repository.QuoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class QuoteUiState(
    val quote: String = "If you haven't surprised yourself yet, you haven't done enough sketching.",
    val author: String = "Josh Collinsworth",
    val isLoading: Boolean = false,
    val error: String? = null
)

class QuoteViewModel : ViewModel() {
    private val repository = QuoteRepository()

    private val _uiState = MutableStateFlow(QuoteUiState())
    val uiState: StateFlow<QuoteUiState> = _uiState.asStateFlow()

    init {
        fetchRandomQuote()
    }

    fun fetchRandomQuote() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            repository.getRandomQuote()
                .onSuccess { quote ->
                    _uiState.value = QuoteUiState(
                        quote = quote.quote,
                        author = quote.author,
                        isLoading = false,
                        error = null
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Error desconocido al momento"
                    )
                }
        }
    }
}
