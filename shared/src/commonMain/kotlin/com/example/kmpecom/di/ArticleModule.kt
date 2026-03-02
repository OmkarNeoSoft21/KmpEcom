package com.example.kmpecom.di

import com.example.kmpecom.article.ArticleViewModel
import com.example.kmpecom.article.data.ArticleService
import com.example.kmpecom.article.data.ArticleUseCase
import org.koin.dsl.module

val articleModule = module {
    
    single<ArticleService> { ArticleService(get()) }
    single<ArticleUseCase> { ArticleUseCase(get()) }
    single<ArticleViewModel> { ArticleViewModel(get()) }
   
}