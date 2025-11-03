package com.example.home.components.bottombar

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun HomeBottomBar(
    selected: HomeTab,
    onSelect: (HomeTab) -> Unit
) {
    NavigationBar {
        listOf(HomeTab.Home, HomeTab.List).forEach { tab ->
            NavigationBarItem(
                selected = tab == selected,
                onClick = { if (tab != selected) onSelect(tab) },
                icon = tab.icon,
                label = { Text(tab.label) }
            )
        }
    }
}