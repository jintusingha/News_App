package com.jintu.news_app.data.repository

import com.jintu.news_app.data.Mappers.toNewsArticle
import com.jintu.news_app.data.remote.NewsApiService
import com.jintu.news_app.domain.model.NewsArticle
import com.jintu.news_app.domain.repository.NewsRepository
import javax.inject.Inject


class NewsRepositoryImpl @Inject constructor (private val api: NewsApiService): NewsRepository{
    override suspend fun getNews(): List<NewsArticle> {
        return  try {
            val apikey="5bfe1e1ef1d8451ba1f5895846fb2c1a"
            val response=api.getTopNews("us",apikey)

            response.articles.map { it.toNewsArticle() }


        }catch (e: Exception){
            throw e
        }
    }

}