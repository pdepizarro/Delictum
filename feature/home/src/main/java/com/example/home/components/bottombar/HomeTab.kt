package com.example.home.components.bottombar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable

enum class HomeTab(val label: String, val icon: @Composable () -> Unit) {
    Home("Home", { Icon(Icons.Filled.Home, contentDescription = "Home") }),
    List("List", { Icon(Icons.Filled.Menu, contentDescription = "List") });
}