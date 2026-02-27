package com.example.kmpecom.article

import com.example.kmpecom.BaseViewModel
import com.example.kmpecom.article.data.ArticleService
import com.example.kmpecom.article.data.ArticleUseCase
import com.example.kmpecom.article.domain.Article
import com.example.kmpecom.article.domain.ArticleState
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class ArticleViewModel() : BaseViewModel() {
    private val _articleState: MutableStateFlow<ArticleState> = MutableStateFlow(ArticleState())
    val articleState: StateFlow<ArticleState> get() = _articleState
    private val useCase: ArticleUseCase

    init {
        val httpClient = HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }

        }
        val service = ArticleService(httpClient)
        useCase = ArticleUseCase(service)
        getArticles()
    }

    private fun getArticles() {
        scope.launch {
            val articles = useCase.fetchArticles()
            _articleState.emit(
                ArticleState(
                    articles = articles,
                    loading = false,
                    error = null,
                )
            )
        }
    }
}