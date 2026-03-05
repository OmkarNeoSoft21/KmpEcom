package com.example.kmpecom.article.domain

import com.example.kmpecom.article.data.ArticleItemModel
import com.example.kmpecom.article.data.ArticleRepository
import com.example.kmpecom.article.data.ArticleService
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toLocalDateTime
import kotlin.math.abs
import kotlin.time.Clock
import kotlin.time.Instant

class ArticleUseCase(private val articleService: ArticleRepository) {
    suspend fun fetchArticles(isForceFetch: Boolean): List<Article> {
        return toMap(articleService.getArticles(isForceFetch))
    }

    fun toMap(list: List<ArticleItemModel?>): List<Article> {
        return list.map {
            Article(
                id = it.hashCode(),
                date = getDaysAgoString(it?.publishedAt ?: ""),
                title = it?.title ?: "",
                desc = it?.description ?: "",
                imageUrl = it?.urlToImage ?: "",
            )
        }
    }

    fun getDaysAgoString(date: String): String{
        if (date.isEmpty()) return "--||--"
        val today = Clock.System.now().toLocalDateTime(TimeZone.Companion.currentSystemDefault()).date
        val days = today.daysUntil(
            Instant.Companion.parse(date).toLocalDateTime(TimeZone.Companion.currentSystemDefault()).date
        )
        val result = when(abs(days)){
            0 -> "Today"
            1 -> "Yesterday"
            else -> "${abs(days)} days ago"
        }
        return result
    }
}