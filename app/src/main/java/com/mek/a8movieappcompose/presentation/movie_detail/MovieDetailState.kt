package com.mek.a8movieappcompose.presentation.movie_detail

import com.mek.a8movieappcompose.domain.model.MovieDetail

data class MovieDetailState(
    val isLoading : Boolean = false,
    val movie : MovieDetail? = null,
    val error : String = ""
)