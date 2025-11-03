package com.example.home.navigation.flow

import androidx.navigation.NavHostController
import com.example.workinprogress.WorkInProgressScreenComposable
import com.example.workinprogress.WorkInProgressScreenComposable2
import com.pph.flow.NavigationFlow
import com.pph.uinavigation.ScreenComposable

class HomeNavigationFlow(
    private val navController: NavHostController
) : NavigationFlow {
    override fun start() {}

    override fun screenComposables(): List<ScreenComposable> = listOf(

        WorkInProgressScreenComposable(),
        WorkInProgressScreenComposable2()
    )
}