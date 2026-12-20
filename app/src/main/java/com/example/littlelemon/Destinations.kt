package com.example.littlelemon

// Nom du fichier de SharedPreferences, partagé par tous les écrans

const val  PREFS_NAME = "LittleLemon"
interface Destinations {
    val route: String
}

object Onboarding: Destinations {
    override val route = "Onboarding"
}

object Home: Destinations {
    override val route = "Home"
}

object Profile: Destinations {
    override val route = "Profile"
}