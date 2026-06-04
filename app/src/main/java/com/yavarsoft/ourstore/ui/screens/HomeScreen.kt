package com.yavarsoft.ourstore.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.yavarsoft.ourstore.Greeting

@Composable
fun HomeScreen(){
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Greeting(
            name = "Home",
            modifier = Modifier.padding(innerPadding)
        )
        Text(
            text = "این متن برای تفکیک برنچ ها است، این اولین باره که دارم از برنچ های متنوع استفاده میکنم."
        )
    }


}