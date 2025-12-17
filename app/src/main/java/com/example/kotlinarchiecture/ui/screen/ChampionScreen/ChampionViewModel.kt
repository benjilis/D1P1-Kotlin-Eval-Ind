package com.example.kotlinarchiecture.ui.screen.ChampionScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlinarchiecture.domain.repository.ChampionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

/**
 * Gère la logique de l'écran.
 * Il fait le lien entre le Repository et l'UI
 */
class ChampionViewModel(): ViewModel(), KoinComponent {
    //injection du repos
    private val repo: ChampionRepository by inject()

    private val _state=MutableStateFlow(ChampionState())

    val state: StateFlow<ChampionState> = _state

    /**
     * Fonction pour charger un champion.
     * Utilise les Coroutines pour ne pas bloquer l'appli.
     */
    fun loadChampion(){
        viewModelScope.launch{
            //récupere les états
            _state.value=_state.value.copy(isLoading = true, error = null)

            //appel du repos
            val result= repo.getMockChampion()

            //!condition a revoir !
            //si resultat est nul
            result.let { champion ->

                _state.update { it.copy(isLoading = false, champion = champion, error = null) }
            }
        }
    }
}