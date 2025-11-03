package com.example.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import com.example.home.components.bottombar.HomeTab

@Composable
fun HomeScreen(
    selectedTab: HomeTab,
    onSelectTab: (HomeTab) -> Unit,
    content: @Composable ((Modifier) -> Unit)
) {
    Scaffold(
        bottomBar = {
            NavigationBar {
                listOf(HomeTab.Home, HomeTab.List).forEach { tab ->
                    NavigationBarItem(
                        selected = tab == selectedTab,
                        onClick = { if (tab != selectedTab) onSelectTab(tab) },
                        icon = tab.icon,
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { padding -> content(Modifier.padding(padding)) }
}