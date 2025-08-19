package com.example.movieassignmentapp.ui.moviedetails

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.movieassignmentapp.data.model.MovieResponse

class MovieDetailsViewModel() : ViewModel() {
    private val _movieDetails = MutableLiveData<MovieResponse>()
    val movieDetails: LiveData<MovieResponse> get() = _movieDetails

    fun setMovieDetails(movie: MovieResponse) {
        _movieDetails.value = movie
    }
}