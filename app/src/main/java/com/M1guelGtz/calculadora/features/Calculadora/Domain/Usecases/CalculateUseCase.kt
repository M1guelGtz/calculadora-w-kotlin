package com.M1guelGtz.calculadora.features.Calculadora.Domain.Usecases

class CalculateUseCase {
    fun execute(firstOperand: Double, secondOperand: Double, operator: String): Double {
        return when (operator) {
            "+" -> firstOperand + secondOperand
            "-" -> firstOperand - secondOperand
            "*" -> firstOperand * secondOperand
            "/" -> if (secondOperand != 0.0) firstOperand / secondOperand else Double.NaN
            else -> 0.0
        }
    }

}