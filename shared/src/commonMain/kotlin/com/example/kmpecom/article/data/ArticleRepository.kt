package com.example.kmpecom.article.data

class ArticleRepository(
    private val dataSources: ArticleDataSources,
    private val service: ArticleService
) {

    suspend fun getArticles(): List<ArticleItemModel?> {
        val articles = dataSources.getAllArticles()
        println("articles size :  ${articles.size}")
        if (articles.isEmpty()) {
            val fetchArticles = service.fetchArticles()
            dataSources.clearArticles()
            dataSources.insertArticles(fetchArticles)
            return fetchArticles
        }
        return articles
    }

}