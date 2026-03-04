package com.example.kmpecom.di

import com.example.kmpecom.article.ArticleViewModel
import com.example.kmpecom.article.data.ArticleDataSources
import com.example.kmpecom.article.data.ArticleRepository
import com.example.kmpecom.article.data.ArticleService
import com.example.kmpecom.article.domain.ArticleUseCase
import org.koin.dsl.module

val articleModule = module {
    
    single<ArticleService> { ArticleService(get()) }
    single<ArticleUseCase> { ArticleUseCase(get()) }
    single<ArticleViewModel> { ArticleViewModel(get()) }
    single<ArticleDataSources> { ArticleDataSources(get()) }
    single<ArticleRepository> { ArticleRepository(get(),get()) }

}