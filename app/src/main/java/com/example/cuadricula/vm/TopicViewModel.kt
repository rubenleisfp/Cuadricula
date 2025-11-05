package com.example.cuadricula.vm

import androidx.lifecycle.ViewModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.cuadricula.data.DataSource

class TopicViewModel  : ViewModel(){
    //Envolvemos nuestra lista dentro de un _uiState
    private val _uiState = MutableStateFlow(TopicState(emptyList()))
    //UiState es una copia de _uiState no modificable
    val uiState: StateFlow<TopicState> = _uiState.asStateFlow()


    /**
     * Carga la lista de affirmations
     *
     */
    fun loadTopics() {
        _uiState.value.topics = DataSource().loadTopics()
    }

}