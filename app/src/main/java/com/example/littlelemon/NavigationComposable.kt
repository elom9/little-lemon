package com.example.littlelemon

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable


@Composable
fun MyNavigation(navController: NavHostController, modifier: Modifier = Modifier ) {

    val context = LocalContext.current

    // Calculé une seule fois : Home si l'utilisateur est déjà enregistré, sinon Onboarding

    val startDestination = remember {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val email = prefs.getString("email", "") ?: ""
        if (email.isNotBlank()) Home.route else Onboarding.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Onboarding.route) { Onboarding(navController) }
        composable(Home.route) { Home(navController) }
        composable(Profile.route) { Profile(navController) }
    }

}