package com.example.statelifecycle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.statelifecycle.ui.theme.StateLifeCycleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StateLifeCycleTheme {
                ExampleLoad(viewModel = ExampleViewModel())
            }
        }
    }
}

// Gerer un etat localement il faut utiliser remember et mutableStateOf

// Limite l'etat est lie au composable et l'etat peut etre
// perdue lors de la recreation complete de l'ecran

// Situation : rotation de l’écran  && retour à l’écran après navigation

// Solution utilisation d'un ViewModel()
@Composable
fun ExampleRemember() {

    var count  by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Valuer: $count")

        Button(
            onClick = { count++ }
        ) {
            Text("Ajouter")
        }
    }
}

@Composable
fun ExampleLoad(
    viewModel: ExampleViewModel
){
    LaunchedEffect(Unit) {
        viewModel.LoadData()
    }

    Text(viewModel.message.value)
}