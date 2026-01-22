package com.M1guelGtz.calculadora.features.Calculadora.Presentation.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.M1guelGtz.calculadora.features.Calculadora.Presentation.ViewModels.CalculadoraViewModel

@Composable
fun CalculadoraScreen(viewModel: CalculadoraViewModel = viewModel()) {
    val displayState by viewModel.displayState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()

            .padding(10.dp, 50.dp)
            .padding(bottom = 32.dp)
        ,
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.End
    ) {
        Text(
            text = "$displayState",
            fontSize = 30.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.End
        )

        val buttons = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("C", "0", "=", "+")
        )
        Column (modifier = Modifier.fillMaxWidth()
            .padding(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(30.dp)
        ) {
            buttons.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    row.forEach { char ->
                        Button(
                            onClick = {
                                when (char) {
                                    "C" -> viewModel.onClearClick()
                                    "=" -> viewModel.onCalculateClick()
                                    "+", "-", "*", "/" -> viewModel.onOperatorClick(char)
                                    else -> viewModel.onDigitClick(char)
                                }
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = char, fontSize = 24.sp)
                        }
                    }
                }
            }
        }
    }
}
