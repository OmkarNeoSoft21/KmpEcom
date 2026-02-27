package com.example.kmpecom.article.data
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class ArticleResponse(
    @SerialName("articles")
    val articles: List<ArticleItemModel?>?= null,
    @SerialName("status")
    val status: String?= null,
    @SerialName("totalResults")
    val totalResults: Int?= null
)

@Serializable
data class ArticleItemModel(
    @SerialName("author")
    val author: String?= null,
    @SerialName("content")
    val content: String?= null,
    @SerialName("description")
    val description: String?= null,
    @SerialName("publishedAt")
    val publishedAt: String?= null,
    @SerialName("source")
    val source: Source?= null,
    @SerialName("title")
    val title: String?= null,
    @SerialName("url")
    val url: String?= null,
    @SerialName("urlToImage")
    val urlToImage: String?= null
)

@Serializable
data class Source(
    @SerialName("id")
    val id: String?= null,
    @SerialName("name")
    val name: String?= null
)



