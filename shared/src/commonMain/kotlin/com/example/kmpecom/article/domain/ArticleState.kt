package com.example.kmpecom.article.domain

data class ArticleState(
    val articles: List<Article> = listOf(),
    val loading: Boolean = false,
    val error: String?= null,
)
