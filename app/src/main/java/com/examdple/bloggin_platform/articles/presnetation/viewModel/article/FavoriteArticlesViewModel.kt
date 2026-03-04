package com.examdple.bloggin_platform.articles.presnetation.viewModel.article

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examdple.bloggin_platform.articles.domain.ArticleService
import com.examdple.bloggin_platform.articles.domain.model.Article
import com.examdple.bloggin_platform.articles.presnetation.state.article.ArticlesScreenState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FavoriteArticlesViewModel(
    private val articleService: ArticleService,
    private val dispatcher: CoroutineDispatcher
) : ViewModel() {
    private val _uiState = MutableStateFlow(ArticlesScreenState())
    val uiState = _uiState.asStateFlow()

    init {
        loadFavoriteArticles()
    }

    fun changeCurrentArticle(article: Article) {
        _uiState.update {
            it.copy(
                article = article
            )
        }
    }

    fun changeShowDialogState(state: Boolean) {
        _uiState.update {
            it.copy(
                showDialog = state
            )
        }
    }

    private fun loadFavoriteArticles() {
        _uiState.update {
            it.copy(
                isLoading = true
            )
        }

        viewModelScope.launch(dispatcher) {
            try {
                articleService.findAllFavorites().collect { articles ->
                    _uiState.update { state ->
                        state.copy(
                            articles = articles,
                            isLoading = false
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }
}