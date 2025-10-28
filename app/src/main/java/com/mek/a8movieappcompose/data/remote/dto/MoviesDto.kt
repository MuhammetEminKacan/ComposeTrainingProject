package com.mek.a8movieappcompose.data.remote.dto


import com.google.gson.annotations.SerializedName
import com.mek.a8movieappcompose.domain.model.Movie

data class MoviesDto(
    @SerializedName("Response")
    val response: String?,
    @SerializedName("Search")
    val search: List<Search?>?,
    @SerializedName("totalResults")
    val totalResults: String?
)

fun MoviesDto.toMovieList(): List<Movie> {
    return search!!.map { search ->
        Movie(search?.imdbID, search?.poster, search?.title, search?.year)
    }
}