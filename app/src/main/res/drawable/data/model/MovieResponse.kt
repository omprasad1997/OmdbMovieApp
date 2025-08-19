package com.example.movieassignmentapp.data.model

import android.os.Parcel
import android.os.Parcelable

data class MovieResponse(
    val Actors: String?,
    val Awards: String?,
    val BoxOffice: String?,
    val Country: String?,
    val DVD: String?,
    val Director: String?,
    val Genre: String?,
    val Language: String?,
    val Metascore: String?,
    val Plot: String?,
    val Poster: String?,
    val Production: String?,
    val Rated: String?,
    val Ratings: List<Rating>?,
    val Released: String?,
    val Response: String?,
    val Runtime: String?,
    val Title: String?,
    val Type: String?,
    val Website: String?,
    val Writer: String?,
    val Year: String?,
    val imdbID: String?,
    val imdbRating: String?,
    val imdbVotes: String?
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.createTypedArrayList(Rating.CREATOR),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(Actors)
        parcel.writeString(Awards)
        parcel.writeString(BoxOffice)
        parcel.writeString(Country)
        parcel.writeString(DVD)
        parcel.writeString(Director)
        parcel.writeString(Genre)
        parcel.writeString(Language)
        parcel.writeString(Metascore)
        parcel.writeString(Plot)
        parcel.writeString(Poster)
        parcel.writeString(Production)
        parcel.writeString(Rated)
        parcel.writeTypedList(Ratings)
        parcel.writeString(Released)
        parcel.writeString(Response)
        parcel.writeString(Runtime)
        parcel.writeString(Title)
        parcel.writeString(Type)
        parcel.writeString(Website)
        parcel.writeString(Writer)
        parcel.writeString(Year)
        parcel.writeString(imdbID)
        parcel.writeString(imdbRating)
        parcel.writeString(imdbVotes)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<MovieResponse> {
        override fun createFromParcel(parcel: Parcel): MovieResponse = MovieResponse(parcel)
        override fun newArray(size: Int): Array<MovieResponse?> = arrayOfNulls(size)
    }
}
