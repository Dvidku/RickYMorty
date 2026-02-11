package com.example.rickymorty.adapter

import com.google.gson.annotations.SerializedName

data class EpisodeResponse(
    val info: Info,
    @SerializedName("results") val episodios: List<Episodio>
)

data class Episodio(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("air_date") val fecha: String,
    @SerializedName("episode") val episodio: String,
    @SerializedName("characters") val personajes : List<String>
)

data class Info(
    val next: String?
)
