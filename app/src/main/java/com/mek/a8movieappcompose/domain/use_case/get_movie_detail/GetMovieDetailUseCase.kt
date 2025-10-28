package com.mek.a8movieappcompose.domain.use_case.get_movie_detail

import coil.network.HttpException
import com.mek.a8movieappcompose.data.remote.dto.toMovieDetail
import com.mek.a8movieappcompose.data.remote.dto.toMovieList
import com.mek.a8movieappcompose.domain.model.Movie
import com.mek.a8movieappcompose.domain.model.MovieDetail
import com.mek.a8movieappcompose.domain.repository.MovieRepository
import com.mek.a8movieappcompose.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.IOError
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(private val repository: MovieRepository) {


    fun executeGetMovieDetail(imdbId : String) : Flow<Resource<MovieDetail>> = flow {
        try {
            emit(Resource.Loading())
            val movieDetail = repository.getMovieDetail(imdbId = imdbId)
            emit(Resource.Success(movieDetail.toMovieDetail()))
        }catch (e : IOError) {
            emit(Resource.Error(message = "no internet connection"))
        }catch (e : HttpException) {
            emit(Resource.Error(message = e.localizedMessage ?: "error"))
        }
    }




}