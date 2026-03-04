package com.example.kmpecom.di

import com.example.kmpecom.article.ArticleViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.koin.core.context.startKoin

fun koinInit(){
    val modules = sharedKoinModule
    startKoin {
        modules(modules)
    }
}
class KoinInjector : KoinComponent {
    val articleViewModel : ArticleViewModel by inject()
}