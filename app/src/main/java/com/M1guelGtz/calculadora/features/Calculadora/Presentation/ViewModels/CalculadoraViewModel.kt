package com.M1guelGtz.calculadora.features.Calculadora.Presentation.ViewModels

import androidx.lifecycle.ViewModel
import com.M1guelGtz.calculadora.features.Calculadora.Domain.Usecases.CalculateUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CalculadoraViewModel : ViewModel() {
    private val _displayState = MutableStateFlow("0")
    val displayState: StateFlow<String> = _displayState.asStateFlow()

    private var firstOperand: Double? = null
    private var operator: String? = null
    private var isNewInput = true

    fun onDigitClick(digit: String) {
        if (isNewInput) {
            _displayState.value = digit
            isNewInput = false
        } else {
            if (_displayState.value == "0") {
                _displayState.value = digit
            } else {
                _displayState.value += digit
            }
        }
    }
    fun onOperatorClick(op: String) {
        firstOperand = _displayState.value.toDoubleOrNull()
        operator = op
        isNewInput = true
    }
    fun onCalculateClick() {
        val secondOperand = _displayState.value.toDoubleOrNull()
        if (firstOperand != null && operator != null && secondOperand != null) {
            val result = CalculateUseCase().execute(firstOperand!!, secondOperand, operator!!)
            _displayState.value = formatResult(result)
            firstOperand = null
            operator = null
            isNewInput = true
        }
    }
    fun onClearClick() {
        _displayState.value = "0"
        firstOperand = null
        operator = null
        isNewInput = true
    }
    private fun formatResult(result: Double): String {
        return if (result % 1 == 0.0) {
            result.toInt().toString()
        } else {
            result.toString()
        }
    }
}