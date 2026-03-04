package com.example.kmpecom.article.data

import example.kmpecom.db.KmpEcomDatabase

class ArticleDataSources(
    private val database: KmpEcomDatabase
) {
    fun getAllArticles(): List<ArticleItemModel> =
        database.kmpEcomDatabaseQueries.selectAllArticle(::mapToArticle).executeAsList()

    fun clearArticles() =
        database.kmpEcomDatabaseQueries.removeAllArticle()

    fun insertArticles(articles: List<ArticleItemModel?>) {
        database.kmpEcomDatabaseQueries.transaction {
            articles.forEach { article ->
                database.kmpEcomDatabaseQueries.insertArticle(
                    title = article?.title ?: "",
                    desc = article?.description ?: "",
                    date = article?.publishedAt ?: "",
                    imageUrl = article?.urlToImage
                )
            }
        }
    }

    private fun mapToArticle(
        title: String,
        desc: String?,
        date: String,
        url: String?
    ): ArticleItemModel {
        return ArticleItemModel(
            title = title,
            description = desc,
            publishedAt = date,
            urlToImage = url
        )
    }
}