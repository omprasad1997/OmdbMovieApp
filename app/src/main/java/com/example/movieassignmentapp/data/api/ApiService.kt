package com.example.movieassignmentapp.data.api

import com.example.movieassignmentapp.data.model.MovieResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET(".")
    suspend fun getMovieDetails(
        @Query("t") title: String
    ): Response<MovieResponse>
}