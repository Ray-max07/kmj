package com.rayk.olympusclush.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.rayk.olympusclush.ui.screen.authentification.login.LoginPage
import com.rayk.olympusclush.ui.screen.onboarding.OnboardingScreen


@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier){
    NavHost(
        navController = navController,
        startDestination = ROUTES.Onboarding.name
    ) {
        composable (ROUTES.Onboarding.name){ OnboardingScreen(navController) }
        composable (ROUTES.Login.name){ LoginPage(modifier = Modifier) }

    }
}