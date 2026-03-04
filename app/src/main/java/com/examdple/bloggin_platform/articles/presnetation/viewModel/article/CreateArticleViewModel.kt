package com.examdple.bloggin_platform.articles.presnetation.viewModel.article

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStore
import com.examdple.bloggin_platform.articles.domain.ArticleService
import com.examdple.bloggin_platform.articles.domain.model.Article
import com.examdple.bloggin_platform.articles.presnetation.state.article.CreateArticleScreenState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import kotlin.time.Clock
import kotlin.uuid.Uuid

class CreateArticleViewModel(
    private val articleService: ArticleService,
    private val dispatcher: CoroutineDispatcher,
    private val tokensDataStore: TokensDataStore
) : ViewModel() {

    private var _uiState =
        MutableStateFlow(CreateArticleScreenState())
    val uiState = _uiState.asStateFlow()

    val coroutineErrorHandler = CoroutineExceptionHandler { _, throwable ->
        throwable.printStackTrace()
        _uiState.update {
            it.copy(
                isLoading = false,
                error = throwable.message
            )
        }
    }

    fun onTitleChange(title: String) {
        _uiState.update {
            it.copy(
                title = title,
                titleError = when {
                    title.isBlank() -> "Title cannot be empty"
                    title.length < 3 -> "Title must be at least 3 characters"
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
                    content.isBlank() -> "Title cannot be empty"
                    content.length < 3 -> "Title must be at least 3 characters"
                    else -> null
                }
            )
        }
    }

    fun saveArticle(title: String, content: String) {
        _uiState.update {
            it.copy(
                isLoading = true
            )
        }

        viewModelScope.launch(dispatcher + coroutineErrorHandler) {
            try {
                articleService.save(
                    Article(
                        id = UUID.randomUUID().toString(),
                        title = title,
                        content = content,
                        publishedAt = Clock.System.now().toString(),
                        userId = tokensDataStore.userId.first()
                    )
                )
            } catch (throwable: Exception) {
                throwable.printStackTrace()
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = throwable.message
                    )
                }
            }
        }

    }
}