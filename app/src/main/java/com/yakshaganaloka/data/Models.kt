package com.yakshaganaloka.data

import com.google.firebase.firestore.GeoPoint
import java.util.Date

data class Mela(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val imageUrl: String = ""
)

data class Performance(
    val id: String = "",
    val melaId: String = "",
    val melaName: String = "",
    val locationName: String = "",
    val geoPoint: GeoPoint? = null,
    val date: Date = Date(),
    val type: String = "Harake Seve" // or "Bayalata"
)

data class Artist(
    val id: String = "",
    val name: String = "",
    val role: String = "", // Bhagavata, Veshadhari
    val bio: String = "",
    val imageUrl: String = "",
    val galleryImages: List<String> = emptyList()
)

data class RadioClip(
    val id: String = "",
    val title: String = "",
    val artistName: String = "",
    val audioUrl: String = "",
    val duration: String = ""
)
