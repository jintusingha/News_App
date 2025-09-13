package com.jintu.news_app.presentation

import com.jintu.news_app.domain.model.NewsArticle

sealed class UiEvents {
    data class NavigateToDetail(val article: NewsArticle) : UiEvents()
}