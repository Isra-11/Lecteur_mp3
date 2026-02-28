package fr.iutlan.lecteur_mp3.Api

data class Track(
    val id: String,
    val name: String,
    val artist_name: String,
    val audio: String
)