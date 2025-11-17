package com.example.expenseco_pilot.core.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash_screen")
    data object Onboarding : Screen("onboarding_screen")
    data object Home : Screen("home_screen") // For after onboarding
    // Add other screens like Login, Details, etc. here
}