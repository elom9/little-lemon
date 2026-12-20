package com.example.littlelemon

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.littlelemon.ui.theme.Primary1
import com.example.littlelemon.ui.theme.Primary2

@Composable
fun Onboarding(navController: NavHostController, modifier: Modifier = Modifier) {

    val context = LocalContext.current
    // remember + mutableStateOf : la valeur survit aux recompositions
    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }

    Column( modifier = modifier
        .fillMaxSize()
        .background(Color.White)
    ) {
        // 1. En-tête : le logo
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Little Lemon logo",
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(16.dp)
        )

        // 2. Bandeau vert
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Primary1)
                .padding(vertical = 40.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Let's get to know you",
                color = Color.White,
                fontSize = 28.sp
            )
        }

        // 3. Titre de la section

        Text(
            text = "Personal information",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 32.dp, bottom = 24.dp)
        )

        // 4. Les trois champs, les uns sous les autres

        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LabeledTextField(
                label = "First name",
                value = firstName,
                onValueChange = { firstName = it }
            )
            LabeledTextField(
                label = "Last name",
                value = lastName,
                onValueChange = { lastName = it }
            )
            LabeledTextField(
                label = "Email",
                value = email,
                onValueChange = { email = it },
                keyboardType = KeyboardType.Email
            )
        }

        // Pousse le bouton vers le bas de l'écran
        Spacer(modifier = Modifier.weight(1f))

        // 5. Bouton d'inscription

        Button(
            onClick = {
                if (firstName.isBlank() || lastName.isBlank() || email.isBlank()) {
                    Toast.makeText(
                        context,
                        "L'enregistrement n'a pas abouti. Veuillez saisir toutes les données.",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                        .edit()
                        .putString("firstName", firstName.trim())
                        .putString("lastName", lastName.trim())
                        .putString("email", email.trim())
                        .apply()
                    Toast.makeText(context, "Enregistrement réussi !", Toast.LENGTH_SHORT).show()
                    // On va sur Home et on retire Onboarding de la pile
                    navController.navigate(Home.route) {
                        popUpTo(Onboarding.route) { inclusive = true }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Primary2,
                contentColor = Color.Black
            )
        ) {
            Text(text = "Register", fontSize = 18.sp)
        }




    }


}

// Petit composable réutilisable : une étiquette + un champ
@Composable
private fun LabeledTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text
) {

    Column {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        )
    }


}

@Preview(showBackground = true)
@Composable
fun OnboardingPreview(){
    Onboarding(rememberNavController())
}