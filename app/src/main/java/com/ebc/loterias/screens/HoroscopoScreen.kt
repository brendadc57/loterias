package com.ebc.loterias.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ebc.loterias.viewModel.HoroscopoViewModel


@Preview(showBackground = true)
@Composable
fun HoroscopoScreen(
    navController: NavController = rememberNavController(),
    viewModel: HoroscopoViewModel = HoroscopoViewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = viewModel.inputNumber.value,
            onValueChange = {
                viewModel.inputNumber.value = it
            },
            label = {
                Text(text = "Escribe tu número de signo (1-12)")
            },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number
            )
        )

        viewModel.errorMessage.value?.let {
            Text(text = it, color = Color.Red)
        }

        Button(
            onClick = viewModel::obtenerHoroscopo,
            modifier = Modifier.padding(15.dp)
        ) {
            Text(text = "¡Ver mi horóscopo!")
        }

        if (viewModel.isLoading.value) {
            CircularProgressIndicator()
        }

        viewModel.resultado.value?.let {
            Text(
                text = it,
                modifier = Modifier
                    .padding(top = 15.dp)
                    .align(Alignment.CenterHorizontally)
            )
        }
    }
}