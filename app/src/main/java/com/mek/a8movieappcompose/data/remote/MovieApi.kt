package com.mek.a8movieappcompose.data.remote

import com.mek.a8movieappcompose.data.remote.dto.MovieDetailDto
import com.mek.a8movieappcompose.data.remote.dto.MoviesDto
import com.mek.a8movieappcompose.util.Constants.API_KEY
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApi {

    // https://www.omdbapi.com/?i=tt3896198&apikey=9c49e375
    // https://www.omdbapi.com/?s=batman&apikey=9c49e375

    @GET(".")
    // burda sadece . koyma sebebimiz base url den sonra yazılacak başka bir link adresi yok
    // direkt parametreler geliyor bu yüzden bişey olmadığını belirtmek için sadece . koyduk
    suspend fun getMovies(
        @Query("s") searchString : String,
        @Query("apikey") apiKey : String = API_KEY
    ) : MoviesDto


    @GET(".")
    // burda sadece . koyma sebebimiz base url den sonra yazılacak başka bir link adresi yok
    // direkt parametreler geliyor bu yüzden bişey olmadığını belirtmek için sadece . koyduk
    suspend fun getMovieDetail(
        @Query("i") imdbId : String,
        @Query("apikey") apiKey : String = API_KEY
    ) : MovieDetailDto

}