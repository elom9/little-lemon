package com.example.littlelemon

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.littlelemon.ui.theme.LittleLemonTheme
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

private const val MENU_URL =
    "https://raw.githubusercontent.com/Meta-Mobile-Developer-PC/Working-With-Data-API/main/menu.json"

class MainActivity : ComponentActivity() {

    // Client réseau Ktor
    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            // GitHub "raw" renvoie le JSON avec le type text/plain :
            // on dit donc à Ktor de décoder aussi ce type-là en JSON
            json(
                Json { ignoreUnknownKeys = true },
                contentType = ContentType.Text.Plain
            )
        }
    }

    // Base de données Room, créée à la première utilisation
    private val database by lazy {
        Room.databaseBuilder(applicationContext, AppDatabase::class.java, "menu.db").build()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Réseau + base de données : en arrière-plan, pour ne pas figer l'écran
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val items = fetchMenu()
                database.menuItemDao().insertAll(items.map { it.toMenuItemRoom() })
            } catch (e: Exception) {
                // Pas de réseau ? On garde simplement les données déjà stockées
                Log.e("LittleLemon", "Impossible de récupérer le menu", e)
            }
        }

        setContent {
            LittleLemonTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyNavigation(
                        navController = navController,
                        database = database,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    private suspend fun fetchMenu(): List<MenuItemNetwork> =
        client.get(MENU_URL).body<MenuNetwork>().menu
}