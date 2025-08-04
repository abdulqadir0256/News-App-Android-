package com.abdulapps.newsapp.model

data class NewsResponse(
    val totalArticles: Int,
    val articles: List<Article>
)
