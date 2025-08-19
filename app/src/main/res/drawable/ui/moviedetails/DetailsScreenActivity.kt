package com.example.movieassignmentapp.ui.moviedetails

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.movieassignmentapp.data.model.MovieResponse
import com.example.movieassignmentapp.databinding.ActivityDetailsScreenBinding

class DetailsScreenActivity : AppCompatActivity() {
    private lateinit var binding : ActivityDetailsScreenBinding
    lateinit var imagePoster : ImageView
    lateinit var textTitle : TextView
    lateinit var textYearGenre : TextView
    lateinit var textRating : TextView
    lateinit var textPlot : TextView
    lateinit var textDirector : TextView
    lateinit var textWriter : TextView
    lateinit var textActors : TextView
    lateinit var textAwards : TextView
    lateinit var textBoxOffice : TextView
    lateinit var textReleased : TextView
    lateinit var textRuntime : TextView
    lateinit var textCountry : TextView
    lateinit var textLanguage : TextView

    private lateinit var movieDetailsViewModel : MovieDetailsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailsScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        movieDetailsViewModel = ViewModelProvider(this)[MovieDetailsViewModel::class.java]

        initViews()

        val movie = intent.getParcelableExtra<MovieResponse>("movie")
        movie?.let {
            movieDetailsViewModel.setMovieDetails(it)
        }

        movieDetailsViewModel.movieDetails.observe(this, Observer { it ->
            Glide.with(this)
                .load(it.Poster).into(imagePoster)
            textTitle.text = it.Title
            textYearGenre.text = it.Year
            textRating.text = it.Rated
            textPlot.text = it.Plot
            textDirector.text = it.Director
            textWriter.text = it.Writer
            textActors.text = it.Actors
            textAwards.text = it.Awards
            textBoxOffice.text = it.BoxOffice
            textReleased.text = it.Released
            textRuntime.text = it.Runtime
            textCountry.text = it.Country
            textLanguage.text = it.Language
        })
    }

    private fun initViews() {
        imagePoster = binding.imagePoster
        textTitle = binding.textTitle
        textYearGenre = binding.textYearGenre
        textRating = binding.textRating
        textPlot = binding.textPlot
        textDirector = binding.textDirector
        textWriter = binding.textWriter
        textActors = binding.textActors
        textAwards = binding.textAwards
        textBoxOffice = binding.textBoxOffice
        textReleased = binding.textReleased
        textRuntime = binding.textRuntime
        textCountry = binding.textCountry
        textLanguage = binding.textLanguage
    }
}