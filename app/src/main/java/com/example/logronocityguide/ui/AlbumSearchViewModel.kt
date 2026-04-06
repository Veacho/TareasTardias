package com.example.logronocityguide.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.logronocityguide.data.AlbumRepository
import com.example.logronocityguide.model.Album
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

data class AlbumSearchUiState(
    val searchTerm: String = "",
    val lastSearchedTerm: String = "",
    val albums: List<Album> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val shouldNavigateToResults: Boolean = false,
)

class AlbumSearchViewModel : ViewModel() {
    private val repository = AlbumRepository()

    private val _uiState = MutableStateFlow(AlbumSearchUiState())
    val uiState: StateFlow<AlbumSearchUiState> = _uiState.asStateFlow()

    fun onSearchTermChange(newTerm: String) {
        _uiState.update {
            it.copy(
                searchTerm = newTerm,
                errorMessage = null,
            )
        }
    }

    fun searchAlbums() {
        val term = uiState.value.searchTerm.trim()
        if (term.isBlank()) {
            _uiState.update {
                it.copy(errorMessage = "Introduce un termino para buscar albums.")
            }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null,
                    shouldNavigateToResults = false,
                )
            }

            try {
                val albums = repository.searchAlbums(term)
                _uiState.update {
                    it.copy(
                        albums = albums,
                        lastSearchedTerm = term,
                        isLoading = false,
                        errorMessage = null,
                        shouldNavigateToResults = true,
                    )
                }
            } catch (_: IOException) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "No se pudo conectar con iTunes. Intentalo de nuevo.",
                    )
                }
            } catch (_: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Se produjo un error al obtener los albums.",
                    )
                }
            }
        }
    }

    fun onResultsNavigated() {
        _uiState.update { it.copy(shouldNavigateToResults = false) }
    }
}
