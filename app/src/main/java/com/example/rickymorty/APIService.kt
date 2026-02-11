package com.example.rickymorty

import com.example.rickymorty.adapter.EpisodeResponse
import com.example.rickymorty.adapter.Episodio
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Url

interface APIService {
    @GET
    suspend fun getEpisodios(@Url url: String): Response<EpisodeResponse>
    @GET("episode/{id}")
    suspend fun getEpisodioIndividual(@Path("id") id: String): Response<Episodio>
}