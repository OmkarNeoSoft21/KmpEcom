package com.example.kmpecom.article.data

import com.example.kmpecom.util.Util
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.url

class ArticleService(val httpClient: HttpClient) {

    val country = "us"
    val category = "business"

    suspend fun fetchArticles(): List<ArticleItemModel?>{
        return httpClient.get {
           url("https://newsapi.org/v2/top-headlines?country=$country&category=$category&apiKey=${Util.API_KEY}")
        }.body<ArticleResponse?>()?.articles ?: listOf()
    }
}