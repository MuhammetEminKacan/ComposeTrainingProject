package com.mek.a8movieappcompose.domain.repository

import com.mek.a8movieappcompose.data.remote.dto.MovieDetailDto
import com.mek.a8movieappcompose.data.remote.dto.MoviesDto

interface MovieRepository {

    suspend fun getMovies(searchString : String) : MoviesDto
    suspend fun getMovieDetail(imdbId : String) : MovieDetailDto
}