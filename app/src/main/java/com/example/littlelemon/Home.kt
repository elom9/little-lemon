package com.example.littlelemon

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.littlelemon.ui.theme.LittleLemonText
import com.example.littlelemon.ui.theme.Primary1
import com.example.littlelemon.ui.theme.Primary2
import java.util.Locale

// Écran "connecté" : il lit la base de données, gère la recherche et la catégorie choisie,
// puis passe la liste filtrée à l'affichage
@Composable
fun Home(navController: NavHostController, database: AppDatabase) {
    // observeAsState : la liste se met à jour dès que Room change
    val menuItems by remember { database.menuItemDao().getAll() }
        .observeAsState(emptyList())

    // Ce que l'utilisateur a tapé (rememberSaveable : survit à une rotation d'écran)
    var searchPhrase by rememberSaveable { mutableStateOf("") }

    // Catégorie choisie : null = aucune (on montre tous les plats)
    var selectedCategory by rememberSaveable { mutableStateOf<String?>(null) }

    // Catégories de base, dans l'ordre de la maquette, puis celles venues du serveur
    // (distinct() supprime les doublons et garde le premier ordre rencontré)
    val baseCategories = listOf("starters", "mains", "desserts", "drinks")
    val categories = (baseCategories + menuItems.map { it.category }).distinct()

    // Deux filtres enchaînés : chacun renvoie une nouvelle liste
    val filteredItems = menuItems
        .filter { selectedCategory == null || it.category == selectedCategory }
        .filter { searchPhrase.isBlank() || it.title.contains(searchPhrase.trim(), ignoreCase = true) }

    HomeContent(
        navController = navController,
        menuItems = filteredItems,
        categories = categories,
        selectedCategory = selectedCategory,
        onCategoryClick = { category ->
            // Un second clic sur la même catégorie la désélectionne
            selectedCategory = if (selectedCategory == category) null else category
        },
        searchPhrase = searchPhrase,
        onSearchPhraseChange = { searchPhrase = it }
    )
}

// Écran "pur" : il ne fait qu'afficher ce qu'on lui donne (facile à prévisualiser)
@Composable
private fun HomeContent(
    navController: NavHostController,
    menuItems: List<MenuItemRoom>,
    categories: List<String>,
    selectedCategory: String?,
    onCategoryClick: (String) -> Unit,
    searchPhrase: String,
    onSearchPhraseChange: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        HomeHeader(navController)

        LazyColumn(modifier = Modifier.weight(1f)) {
            item {
                HeroSection(
                    searchPhrase = searchPhrase,
                    onSearchPhraseChange = onSearchPhraseChange
                )
            }

            item {
                Text(
                    text = "ORDER FOR DELIVERY!",
                    style = LittleLemonText.SectionTitle,
                    modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 12.dp)
                )
            }

            // Boutons de catégories (défilement horizontal)
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(categories) { category ->
                        CategoryChip(
                            label = category,
                            selected = category == selectedCategory,
                            onClick = { onCategoryClick(category) }
                        )
                    }
                }
            }

            item {
                HorizontalDivider(
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp),
                    color = Color.LightGray
                )
            }

            // Message quand les filtres ne laissent aucun plat
            if (menuItems.isEmpty() && (searchPhrase.isNotBlank() || selectedCategory != null)) {
                item {
                    Text(
                        text = "No dish matches your filters",
                        style = LittleLemonText.Paragraph,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            items(menuItems, key = { it.id }) { item ->
                MenuItemRow(item)
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = Color.LightGray
                )
            }
        }
    }
}

@Composable
private fun HomeHeader(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Little Lemon logo",
            modifier = Modifier
                .height(56.dp)
                .align(Alignment.Center)
        )
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Profile",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .align(Alignment.CenterEnd)
                .clickable { navController.navigate(Profile.route) }
        )
    }
}

// La bannière verte : titre, ville, description, image et barre de recherche
@Composable
private fun HeroSection(
    searchPhrase: String,
    onSearchPhraseChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Primary1)
            .padding(16.dp)
    ) {
        Text(
            text = "Little Lemon",
            style = LittleLemonText.Subtitle,
            color = Primary2
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Chicago",
                    style = LittleLemonText.SectionTitle,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "We are a family owned Mediterranean restaurant, focused on traditional recipes served with a modern twist.",
                    style = LittleLemonText.Paragraph,
                    color = Color.White
                )
            }
            Image(
                painter = painterResource(id = R.drawable.hero_image),
                contentDescription = "Hero image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = searchPhrase,
            onValueChange = onSearchPhraseChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            placeholder = { Text(text = "Enter search phrase") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search"
                )
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFEDEFEE),
                unfocusedContainerColor = Color(0xFFEDEFEE),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
    }
}

// Un bouton de catégorie : gris au repos, vert quand il est sélectionné
@Composable
private fun CategoryChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Text(
        text = label.replaceFirstChar { it.uppercase() }, // "starters" -> "Starters"
        style = LittleLemonText.Paragraph,
        fontWeight = FontWeight.Bold,
        color = if (selected) Color.White else Primary1,
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(if (selected) Primary1 else Color(0xFFEDEFEE))
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

// Un plat = texte à gauche, image à droite
@Composable
private fun MenuItemRow(item: MenuItemRoom) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 16.dp)
        ) {
            Text(
                text = item.title,
                style = LittleLemonText.SectionTitle,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.description,
                style = LittleLemonText.Paragraph,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = String.format(Locale.US, "\$%.2f", item.price),
                style = LittleLemonText.Paragraph
            )
        }
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(item.image)
                .crossfade(true)
                .build(),
            contentDescription = item.title,
            contentScale = ContentScale.Crop,
            placeholder = ColorPainter(Color.LightGray),
            onError = { state ->
                Log.e("LittleLemon", "Image KO : ${item.image}", state.result.throwable)
            },
            modifier = Modifier.size(88.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomePreview() {
    HomeContent(
        navController = rememberNavController(),
        menuItems = listOf(
            MenuItemRoom(1, "Greek Salad", "The famous greek salad of crispy lettuce, peppers, olives.", 12.99, "", "starters"),
            MenuItemRoom(2, "Pasta", "Penne with fried aubergines, cherry tomatoes and basil.", 18.99, "", "mains")
        ),
        categories = listOf("starters", "mains", "desserts"),
        selectedCategory = "mains",
        onCategoryClick = {},
        searchPhrase = "",
        onSearchPhraseChange = {}
    )
}