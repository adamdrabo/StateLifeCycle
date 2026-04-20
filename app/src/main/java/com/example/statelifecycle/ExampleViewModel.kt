package com.example.statelifecycle


import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ExampleViewModel: ViewModel()
{
    var message = mutableStateOf("Loading data...")

    fun LoadData() {
        viewModelScope.launch {
            delay(5000)
            message.value = "Your DATA IS READY..."
        }
    }
}