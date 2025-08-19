package com.example.movieassignmentapp.data.model

import android.os.Parcel
import android.os.Parcelable

data class Rating(
    val Source: String?,
    val Value: String?
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(Source)
        parcel.writeString(Value)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Rating> {
        override fun createFromParcel(parcel: Parcel): Rating = Rating(parcel)
        override fun newArray(size: Int): Array<Rating?> = arrayOfNulls(size)
    }
}
