package com.yavarsoft.ourstore.util

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {

    PROFILE("Profile", Icons.Default.AccountBox),
    CHECKOUT("Checkout", Icons.Default.ShoppingCart),
    HOME("Home", Icons.Default.Home)

}