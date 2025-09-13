package com.jintu.news_app.data.Mappers

import com.jintu.news_app.data.remote.Article
import com.jintu.news_app.domain.model.NewsArticle


fun Article.toNewsArticle(): NewsArticle{
    return NewsArticle(
        title=this.title?: "No Title",
        description=this.description?:"No Description",
        imageUrl = this.urlToImage?:"no image",
        url=this.url?:"no url"
    )
}