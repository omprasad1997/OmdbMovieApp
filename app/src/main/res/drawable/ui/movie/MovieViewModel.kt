package com.example.movieassignmentapp.ui.movie

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieassignmentapp.data.model.MovieResponse
import com.example.movieassignmentapp.data.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieViewModel(private val repository: MovieRepository) : ViewModel() {
    private val _movies = MutableLiveData<MovieResponse>()
    val movies: LiveData<MovieResponse> get() = _movies

    private val _errors = MutableLiveData<String>()
    val errors: LiveData<String> get() = _errors


    fun fetchMovies(title:String) {
        viewModelScope.launch {
            try {
                val response = repository.getMovies(title)
                _movies.postValue(response.body())
                } catch (e: Exception) {
                _errors.postValue(e.message)
            }
        }
    }
}