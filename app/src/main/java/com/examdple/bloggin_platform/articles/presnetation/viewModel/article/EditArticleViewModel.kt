package com.examdple.bloggin_platform.articles.presnetation.viewModel.article

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examdple.bloggin_platform.articles.domain.ArticleService
import com.examdple.bloggin_platform.articles.domain.model.Article
import com.examdple.bloggin_platform.articles.presnetation.state.article.EditArticleScreenState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EditArticleViewModel(
    private val articleService: ArticleService,
    private val dispatcher: CoroutineDispatcher,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    val coroutineErrorHandler = CoroutineExceptionHandler { _, throwable ->
        throwable.printStackTrace()
        _uiState.update {
            it.copy(
                isLoading = false,
                error = throwable.message
            )
        }
    }

    private var _uiState =
        MutableStateFlow(EditArticleScreenState())
    val uiState = _uiState.asStateFlow()

    init {
        val articleId = savedStateHandle.get<String>("article_id") ?: ""
        loadArticle(articleId)
    }


    fun onTitleChange(title: String) {
        _uiState.update {
            it.copy(
                title = title,
                titleError = when {
                    title.isBlank() -> "Title cannot be blank"
                    else -> null
                }
            )
        }
    }

    fun onContentChange(content: String) {
        _uiState.update {
            it.copy(
                content = content,
                contentError = when {
                    content.isBlank() -> "Title cannot be blank"
                    else -> null
                }
            )
        }
    }

    private fun loadArticle(articleId: String) {
        viewModelScope.launch(dispatcher + coroutineErrorHandler) {
            try {
                articleService.findById(articleId).collect { article ->
                    _uiState.update { state ->
                        state.copy(
                            id = article.id,
                            title = article.title,
                            content = article.content,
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

    fun updateArticle(article: Article) {
        viewModelScope.launch(dispatcher + coroutineErrorHandler) {
            try {
                articleService.update(article)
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