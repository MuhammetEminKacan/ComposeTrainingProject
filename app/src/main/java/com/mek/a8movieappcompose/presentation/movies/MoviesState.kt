package com.mek.a8movieappcompose.presentation.movies

import com.mek.a8movieappcompose.domain.model.Movie

data class MoviesState(
    val isLoading : Boolean = false,
    val movies : List<Movie> = emptyList(),
    val error : String = "",
    val search : String = "batman"
)