package com.example.littlelemon.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.Font
import com.example.littlelemon.R



// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)

val MarkaziText = FontFamily(
    Font(R.font.markazitext_regular, FontWeight.Normal),
    Font(R.font.markazitext_medium, FontWeight.Medium)
)

val Karla = FontFamily(
    Font(R.font.karla_regular, FontWeight.Normal),
    Font(R.font.karla_medium, FontWeight.Medium),
    Font(R.font.karla_semibold, FontWeight.SemiBold),
    Font(R.font.karla_bold, FontWeight.Bold),
    Font(R.font.karla_extrabold, FontWeight.ExtraBold)
)
object LittleLemonText {
    val DisplayTitle = TextStyle(fontFamily = MarkaziText, fontWeight = FontWeight.Medium, fontSize = 64.sp)
    val Subtitle     = TextStyle(fontFamily = MarkaziText, fontWeight = FontWeight.Normal, fontSize = 40.sp)
    val LeadText     = TextStyle(fontFamily = Karla, fontWeight = FontWeight.Normal, fontSize = 16.sp)
    val SectionTitle = TextStyle(fontFamily = Karla, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
    val CardTitle    = TextStyle(fontFamily = Karla, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    val Paragraph    = TextStyle(fontFamily = Karla, fontWeight = FontWeight.Normal, fontSize = 14.sp)
    val Price        = TextStyle(fontFamily = Karla, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
    val ButtonText   = TextStyle(fontFamily = Karla, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
}