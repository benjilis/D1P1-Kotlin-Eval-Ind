package com.example.kotlinarchiecture.ui.screen.ChampionScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlinarchiecture.domain.repository.ChampionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class ChampionViewModel(): ViewModel(), KoinComponent {
    //injection du repos
    private val repo: ChampionRepository by inject()

    private val _state=MutableStateFlow(ChampionState())

    val state: StateFlow<ChampionState> = _state

    fun loadChampion(){
        viewModelScope.launch{

            _state.value=_state.value.copy(isLoading = true, error = null)

            val result= repo.getMockChampion()

            if (result != null) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    champion = result
                )
            } else {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Aucun champion trouvé"
                )
            }
        }
    }
}