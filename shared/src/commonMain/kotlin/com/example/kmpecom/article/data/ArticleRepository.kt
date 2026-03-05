package com.example.kmpecom.article.data

import kotlinx.coroutines.delay

class ArticleRepository(
    private val dataSources: ArticleDataSources,
    private val service: ArticleService
) {

    suspend fun getArticles(isForceFetch: Boolean = false): List<ArticleItemModel?> {
        if (isForceFetch){
            dataSources.clearArticles()
            return fetchArticles()
        }

        val articles = dataSources.getAllArticles()
        println("articles size :  ${articles.size}")

        if (articles.isEmpty()) {
            return fetchArticles()
        }
        return articles
    }

    private suspend fun fetchArticles() : List<ArticleItemModel?> {
        val fetchArticles = service.fetchArticles()
        dataSources.insertArticles(fetchArticles)
        return fetchArticles
    }

}