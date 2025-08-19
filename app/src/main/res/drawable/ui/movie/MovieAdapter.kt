package com.example.movieassignmentapp.ui.movie

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movieassignmentapp.R
import com.example.movieassignmentapp.data.model.MovieResponse

class MovieAdapter(
    private var movies : List<MovieResponse> = emptyList(),
    private val onItemClick: (MovieResponse) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {


    inner class MovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val posterImage: ImageView = itemView.findViewById(R.id.posterImage)
        private val titleText: TextView = itemView.findViewById(R.id.titleText)
        private val yearText: TextView = itemView.findViewById(R.id.yearText)
        private val imdbIdText: TextView = itemView.findViewById(R.id.imdbIdText)

        fun bind(movie: MovieResponse) {
            titleText.text = movie.Title
            yearText.text = movie.Year
            imdbIdText.text = movie.imdbID

            // Load poster image with Glide
            Glide.with(itemView.context)
                .load(movie.Poster)
                .placeholder(R.drawable.placeholder) // optional placeholder
                .error(R.drawable.error_placeholder_img)       // optional error image
                .into(posterImage)

            // Handle click
            itemView.setOnClickListener {
                onItemClick(movie)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        MovieViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.movie_item_layout, parent, false)
        )

    override fun getItemCount(): Int {
        return movies.size
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) =
        holder.bind(movies[position])

    fun updateMovies(list : List<MovieResponse>){
        this.movies = list
        notifyDataSetChanged()
    }
}
