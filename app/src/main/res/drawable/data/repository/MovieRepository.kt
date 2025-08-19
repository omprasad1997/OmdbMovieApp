package com.example.movieassignmentapp.data.repository

import com.example.movieassignmentapp.data.api.RetrofitInstance

class MovieRepository {
    suspend fun getMovies(title:String) = RetrofitInstance.apiService.getMovieDetails(title)
}