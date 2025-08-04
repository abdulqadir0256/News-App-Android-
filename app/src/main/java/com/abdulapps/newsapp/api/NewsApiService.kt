package com.abdulapps.newsapp.api

import com.abdulapps.newsapp.Constants
import com.abdulapps.newsapp.model.NewsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String = "us",
        @Query("lang") lang: String = "en",
        @Query("token") apiKey: String = Constants.API_KEY
    ): Response<NewsResponse>
}
