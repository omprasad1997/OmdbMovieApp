package com.example.movieassignmentapp

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.movieassignmentapp.data.model.MovieResponse
import com.example.movieassignmentapp.data.repository.MovieRepository
import com.example.movieassignmentapp.ui.movie.MovieViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import retrofit2.Response
import java.net.HttpURLConnection

@OptIn(ExperimentalCoroutinesApi::class)
class MovieViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: MovieRepository
    private lateinit var movieViewModel: MovieViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        repository = mock(MovieRepository::class.java)
        movieViewModel = MovieViewModel(repository)
    }

    @After
    fun tearDown(){
        Dispatchers.resetMain()
    }

    @Test
    fun `fetchMovies sets movies LiveData on success`() = runTest{
        val fakeMovie = MovieResponse("Tom Cruise", "Actor of the Year",
            "","","","","","",
            "","","","",
            "",emptyList(),"","",
            "","Mission Impossible","","","",
            "","","","")

        // Wrap in Response.success()
        val fakeResponse = Response.success(fakeMovie)

        // Mock repository to return the fake movie
        `when`(repository.getMovies("Impossible")).thenReturn(fakeResponse)

        movieViewModel.fetchMovies("Impossible")

        testDispatcher.scheduler.advanceUntilIdle()

        val movie = movieViewModel.movies.getOrAwaitValue()
        assert(movie == fakeMovie)
        //assert(movieViewModel.errors.value == null)
    }

    @Test
    fun `fetchMovies sets movies LiveData on error`() = runTest{
        val errorResponse: Response<MovieResponse> =
            Response.error(HttpURLConnection.HTTP_NOT_FOUND, okhttp3.ResponseBody.create(null, ""))

        // Mock repository to return the fake movie
        `when`(repository.getMovies("")).thenReturn(errorResponse)

        movieViewModel.fetchMovies("")

        testDispatcher.scheduler.advanceUntilIdle()

        // Assert that movies LiveData is still null
        val movie = movieViewModel.movies.value
        assert(movie == null)

        // Assert that error LiveData contains the expected message
        val errorMessage = movieViewModel.errors.getOrAwaitValue()
        assert(errorMessage.isNotEmpty())
    }
}