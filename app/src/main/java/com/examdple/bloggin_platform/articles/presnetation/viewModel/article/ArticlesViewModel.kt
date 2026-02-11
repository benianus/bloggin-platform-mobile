package com.examdple.bloggin_platform.articles.presnetation.viewModel.article

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examdple.bloggin_platform.articles.domain.ArticleService
import com.examdple.bloggin_platform.articles.domain.model.Article
import com.examdple.bloggin_platform.articles.presnetation.state.article.ArticlesScreenState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ArticlesViewModel(
    private val articleService: ArticleService,
    private val dispatcher: CoroutineDispatcher
) : ViewModel() {
    private var _uiState = MutableStateFlow(ArticlesScreenState())
    val uiState = _uiState.asStateFlow()

    val coroutineErrorHandler = CoroutineExceptionHandler { _, throwable ->
        throwable.printStackTrace()
        _uiState.update {
            it.copy(
                error = throwable.message
            )
        }
    }

    init {
        loadArticles()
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

    fun loadArticles() {
        viewModelScope.launch(dispatcher + coroutineErrorHandler) {
            _uiState.update {
                it.copy(
                    isLoading = true
                )
            }

            articleService.findAll()
                .catch { throwable ->
                    throwable.printStackTrace()
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = throwable.message
                        )
                    }
                }.collect { articles ->
                    _uiState.update { state ->
                        state.copy(
                            articles = articles.sortedByDescending { it.publishedAt },
                            isLoading = false
                        )
                    }
                }
        }
    }

    fun deleteArticle(article: Article) {
        _uiState.update {
            it.copy(
                isLoading = true
            )
        }

        viewModelScope.launch(dispatcher) {
            try {
                articleService.delete(article)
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

    fun toggleArticleAsFavorite(article: Article) {
        viewModelScope.launch(dispatcher + coroutineErrorHandler) {
            articleService.toggleArticleAsFavorite(article)
        }
    }


}