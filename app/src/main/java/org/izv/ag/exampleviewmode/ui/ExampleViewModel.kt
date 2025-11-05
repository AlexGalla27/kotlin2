package org.izv.ag.exampleviewmode.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ExampleViewModel: ViewModel() {
    private val _contador = MutableStateFlow(value = 0)
    val contador: StateFlow<Int> = _contador

    fun increment(){
        _contador.value++
    }
}