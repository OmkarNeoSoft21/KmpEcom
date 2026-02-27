package com.example.kmpecom.article.data

import com.example.kmpecom.article.domain.Article

class ArticleUseCase(private val articleService: ArticleService) {
    suspend fun fetchArticles(): List<Article> {
        return toMap(articleService.fetchArticles())
    }
    
    fun toMap(list: List<ArticleItemModel?>): List<Article> {
        return list.map {
            Article(
                id = it.hashCode(),
                date = it?.publishedAt ?: "",
                title = it?.title ?: "",
                desc = it?.description ?: "",
                imageUrl = it?.urlToImage ?: "",
            )
        }
    }
}