package com.yavarsoft.ourstore.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.yavarsoft.ourstore.Greeting

@Composable
fun CheckoutDestination(){
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Greeting(
            name = "Checkout",
            modifier = Modifier.padding(innerPadding)
        )
    }

}