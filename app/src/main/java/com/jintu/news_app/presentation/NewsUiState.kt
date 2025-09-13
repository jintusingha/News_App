package com.jintu.news_app.presentation

import com.jintu.news_app.domain.model.NewsArticle

sealed class NewsUiState{
    object Loading: NewsUiState()
    data class Success(val news:List<NewsArticle>): NewsUiState()
    data class Error(val message:String): NewsUiState()
}

