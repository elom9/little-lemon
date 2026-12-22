package com.example.littlelemon

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Représente tout le JSON reçu : { "menu": [ ... ] }
@Serializable
data class MenuNetwork(
    @SerialName("menu") val menu: List<MenuItemNetwork>
)

// Représente un plat tel qu'il arrive du serveur
@Serializable
data class MenuItemNetwork(
    @SerialName("id") val id: Int,
    @SerialName("title") val title: String,
    @SerialName("description") val description: String,
    @SerialName("price") val price: String,
    @SerialName("image") val image: String,
    @SerialName("category") val category: String
) {
    // Conversion réseau -> entité Room
    fun toMenuItemRoom() = MenuItemRoom(
        id = id,
        title = title,
        description = description,
        price = price.toDoubleOrNull() ?: 0.0,
        image = image,
        category = category
    )
}