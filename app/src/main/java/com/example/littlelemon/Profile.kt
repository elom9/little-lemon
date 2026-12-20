package com.example.littlelemon

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.littlelemon.ui.theme.LittleLemonText
import com.example.littlelemon.ui.theme.Primary1
import com.example.littlelemon.ui.theme.Primary2


@Composable
fun Profile(navController: NavHostController) {

    val context = LocalContext.current
    val sharedPreferences = remember {context.getSharedPreferences( PREFS_NAME, Context.MODE_PRIVATE )}

    // Mêmes clés que celles écrites dans Onboarding.kt
    val firstName = sharedPreferences.getString("firstName", "") ?: ""
    val lastName = sharedPreferences.getString("lastName", "") ?: ""
    val email = sharedPreferences.getString("email", "") ?: ""


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp)

    ) {
        // 1. En-tête : le logo
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Little Lemon logo",
            modifier = Modifier
                .height(64.dp)
                .align(Alignment.CenterHorizontally)


        )

        Spacer(modifier = Modifier.height(48.dp))

        // 2. Données de l'utilisateur

        Text(
            text = "Personal information",
            style = LittleLemonText.SectionTitle,
            color = Primary1

        )

        Spacer(modifier = Modifier.height(24.dp))

        ProfileField(label = "First name", value = firstName)
        Spacer(modifier = Modifier.height(16.dp))

        ProfileField(label = "Last name", value = lastName)
        Spacer(modifier = Modifier.height(16.dp))

        ProfileField(label = "Email", value = email)

        // Pousse le bouton tout en bas de l'écran
        Spacer(modifier = Modifier.weight(1f))

        // 3. Bouton de déconnexion
        Button(
            onClick = {
                sharedPreferences.edit().clear().apply()
                navController.navigate(Onboarding.route) {
                    // On retire Home et Profile de la pile
                    popUpTo(Home.route) { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Primary2,
                contentColor = Color.Black
            )
            )
        { Text(text = "Log out", style = LittleLemonText.ButtonText) }
    }



}

@Composable
private fun ProfileField(label: String, value: String) {
    Column {
        Text(text = label, style = LittleLemonText.Paragraph)
        Spacer(modifier = Modifier.height(4.dp))
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    Profile(rememberNavController())
}