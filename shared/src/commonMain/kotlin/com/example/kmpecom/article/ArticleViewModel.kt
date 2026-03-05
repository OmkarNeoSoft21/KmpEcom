package com.example.kmpecom.article

import com.example.kmpecom.BaseViewModel
import com.example.kmpecom.article.data.ArticleService
import com.example.kmpecom.article.domain.ArticleUseCase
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

class ArticleViewModel(
    val articleUseCase: ArticleUseCase
) : BaseViewModel() {
    private val _articleState: MutableStateFlow<ArticleState> = MutableStateFlow(ArticleState())
    val articleState: StateFlow<ArticleState> get() = _articleState

    init {
        getArticles(false)
    }

     fun getArticles(isForceFetch: Boolean) {
        scope.launch {
            val articles = articleUseCase.fetchArticles(isForceFetch)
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