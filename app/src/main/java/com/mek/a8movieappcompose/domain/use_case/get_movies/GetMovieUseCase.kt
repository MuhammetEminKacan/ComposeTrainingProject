package com.mek.a8movieappcompose.domain.use_case.get_movies

import coil.network.HttpException
import com.mek.a8movieappcompose.data.remote.dto.toMovieList
import com.mek.a8movieappcompose.domain.model.Movie
import com.mek.a8movieappcompose.domain.repository.MovieRepository
import com.mek.a8movieappcompose.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import java.io.IOError
import javax.inject.Inject

class GetMovieUseCase @Inject constructor(private val repository : MovieRepository) {

    fun executeGetMovies(searchString : String) : Flow<Resource<List<Movie>>> = flow {
        try {
            emit(Resource.Loading())
            val movieList = repository.getMovies(searchString = searchString)
            if (movieList.response == "True") {
                emit(Resource.Success(movieList.toMovieList()))
            }else {
                emit(Resource.Error(message = "no movie found!"))
            }
        }catch (e : IOError) {
            emit(Resource.Error(message = "no internet connection"))
        }catch (e : HttpException) {
            emit(Resource.Error(message = e.localizedMessage ?: "error"))
        }
    }


}