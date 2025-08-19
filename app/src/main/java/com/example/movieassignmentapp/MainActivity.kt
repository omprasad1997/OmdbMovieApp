package com.example.movieassignmentapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.movieassignmentapp.data.model.MovieResponse
import com.example.movieassignmentapp.data.repository.MovieRepository
import com.example.movieassignmentapp.databinding.ActivityMainBinding
import com.example.movieassignmentapp.ui.movie.MovieAdapter
import com.example.movieassignmentapp.ui.movie.MovieViewModel
import com.example.movieassignmentapp.ui.movie.MovieViewModelFactory
import com.example.movieassignmentapp.ui.moviedetails.DetailsScreenActivity
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding

    private lateinit var searchView : SearchView
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvNoMoviesFound: TextView

    private lateinit var adapter: MovieAdapter

    private val repository = MovieRepository()

    private var searchJob: Job? = null

    private val movieViewModel : MovieViewModel by viewModels {
        MovieViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initViews()
        setUpUI()

        val searchEditText = searchView.findViewById<EditText>(
            androidx.appcompat.R.id.search_src_text
        )
        searchEditText.hint = "Search movie by title"
        searchEditText.setHintTextColor(Color.GRAY)

        searchView.setOnClickListener {
            searchView.isIconified = false
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {

                return true
            }

            override fun onQueryTextChange(query: String?): Boolean {
                searchJob?.cancel() // cancel previous search if typing fast
                searchJob = lifecycleScope.launch {
                    progressBar.visibility = View.VISIBLE
                    recyclerView.visibility = View.GONE
                    delay(500) // debounce 500ms
                    query?.let {
                        movieViewModel.fetchMovies(query)
                        searchView.clearFocus()
                    }

                }
                return true
            }
        })
    }

    private fun initViews() {
        searchView = binding.searchView
        recyclerView = binding.recyclerView
        progressBar = binding.progressBar
        tvNoMoviesFound = binding.tvNoMoviesFound
    }


    private fun setUpUI() {
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Initialize Adapter
        adapter = MovieAdapter { movie ->
            val intent = Intent(this, DetailsScreenActivity::class.java)
            intent.putExtra("movie", movie)
            startActivity(intent)
        }

        recyclerView.adapter = adapter

        movieViewModel.movies.observe(this, Observer { it ->
            if(it.Response.equals("True",true)){
                val list = mutableListOf<MovieResponse>()
                list.addAll(listOf(it))
                adapter.updateMovies(list)
                progressBar.visibility = View.GONE
                tvNoMoviesFound.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
            } else {
                tvNoMoviesFound.visibility = View.VISIBLE
                progressBar.visibility = View.GONE
                recyclerView.visibility = View.GONE
            }

        })

        movieViewModel.errors.observe(this, Observer { it ->
            it?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })
    }
}