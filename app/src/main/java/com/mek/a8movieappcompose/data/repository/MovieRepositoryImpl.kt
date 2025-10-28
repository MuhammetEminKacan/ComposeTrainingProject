package com.mek.a8movieappcompose.data.repository

import com.mek.a8movieappcompose.data.remote.MovieApi
import com.mek.a8movieappcompose.data.remote.dto.MovieDetailDto
import com.mek.a8movieappcompose.data.remote.dto.MoviesDto
import com.mek.a8movieappcompose.domain.repository.MovieRepository
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(private val api : MovieApi) : MovieRepository {
    override suspend fun getMovies(searchString: String): MoviesDto {
        return api.getMovies(searchString = searchString)
    }

    override suspend fun getMovieDetail(imdbId: String): MovieDetailDto {
        return api.getMovieDetail(imdbId = imdbId)
    }

}