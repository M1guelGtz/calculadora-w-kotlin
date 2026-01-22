package com.M1guelGtz.calculadora.features.Calculadora.Presentation.ViewModels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CalculadoraViewModel : ViewModel (){
    private var _result = MutableStateFlow(0)
    val count : StateFlow<Int> = _result
    fun sumar () {

    }
}