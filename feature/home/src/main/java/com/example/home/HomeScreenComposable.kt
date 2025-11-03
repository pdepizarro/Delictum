package com.example.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.home.components.bottombar.HomeTab
import com.example.home.navigation.flow.HomeNavigationFlow
import com.example.workinprogress.WorkInProgressScreenComposable
import com.example.workinprogress.WorkInProgressScreenComposable2
import com.pph.uinavigation.CoordinatorNavHostScreen
import com.pph.uinavigation.NavAnimation
import com.pph.uinavigation.ScreenComposable
import com.pph.uinavigation.getCoordinatorScreenName
import com.pph.uinavigation.navigateTopLevel

class HomeScreenComposable() : ScreenComposable {

    val mapRoute = getCoordinatorScreenName(WorkInProgressScreenComposable::class)
    val listRoute = getCoordinatorScreenName(WorkInProgressScreenComposable2::class)

    @Composable
    override fun Create() {

        val navController = rememberNavController()
        val screenComposableList = HomeNavigationFlow(navController).screenComposables()

        HomeScreen(
            selectedTab = getSelectedTab(navController),
            onSelectTab = { tab -> onSelectTabHandler(tab, navController) },
            content = { modifier: Modifier ->
                CoordinatorNavHostScreen(
                    modifier = modifier,
                    navHostController = navController,
                    startDestination = WorkInProgressScreenComposable::class,
                    screenComposableList = screenComposableList,
                    navAnimation = NavAnimation.FADE
                )
            }
        )
    }

    @Composable
    private fun getSelectedTab(navController: NavHostController): HomeTab {
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route

        return when (currentRoute) {
            listRoute -> HomeTab.List
            mapRoute -> HomeTab.Home
            else -> HomeTab.Home
        }
    }

    private fun onSelectTabHandler(
        tab: HomeTab,
        navController: NavHostController
    ) {
        val route = if (tab == HomeTab.List) listRoute else mapRoute
        navController.navigateTopLevel(route)
    }
}