package com.sena.nuevoxd.presentation.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.sena.nuevoxd.domain.usecase.GetPokemonUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

private val pokemonViewModel.PokemonUiState: Any

@HiltViewModel
class pokemonViewModel @Inject constructor(
    private val getPokemonUseCase: GetPokemonUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(pokemonUiState)

    val uiState: StateFlow<pokemonUiState> = _uiState.asStateFlow()

    init{
        loadUsers()

    }
    fun loadUsers(){
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isloading = false,
                users = users,
                errorMessage = null
            )
            try {
                val users = getPokemonUseCase()
                _uiState.value = _uiState.value.copy(
                    isloading = false,
                    users = users,
                    errorMessage = null
                )
            } catch (e: Exception) {
                e.printStackTrace()
                _uiState.value = _uiState.value.copy(
                    isloading = false,
                    errorMessage = e.message ?: "Error desconocido"
                )

            }
        }
    }
}