package com.jintu.news_app.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jintu.news_app.domain.model.NewsArticle
import com.jintu.news_app.domain.usecase.GetNewsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject





@HiltViewModel
class NewsViewModel@Inject constructor(
    private val getNewsUseCase: GetNewsUseCase
): ViewModel(){

    private val _uiState= MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = _uiState


    private val _uiEvents = Channel<UiEvents>()
    val uiEvents = _uiEvents.receiveAsFlow()

    init {
        fetchNews()
    }

    private fun fetchNews(){
        viewModelScope.launch {
            try {
                _uiState.value= NewsUiState.Loading
                val newsList=getNewsUseCase.execute()
                _uiState.value= NewsUiState.Success(newsList)
            }catch(e: Exception){
                _uiState.value= NewsUiState.Error(e.message?:"An unknown error occured")
            }
        }
    }


    fun onArticleClicked(article: NewsArticle) {
        viewModelScope.launch {
            _uiEvents.send(UiEvents.NavigateToDetail(article))
        }
    }
}













