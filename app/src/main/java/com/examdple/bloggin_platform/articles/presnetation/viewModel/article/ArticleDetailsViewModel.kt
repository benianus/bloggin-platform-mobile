package com.examdple.bloggin_platform.articles.presnetation.viewModel.article

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examdple.bloggin_platform.articles.domain.ArticleService
import com.examdple.bloggin_platform.articles.presnetation.state.article.ArticleDetailsScreenState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ArticleDetailsViewModel(
    private val articleService: ArticleService,
    private val dispatcher: CoroutineDispatcher,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private var _uitState =
        MutableStateFlow(ArticleDetailsScreenState())

    val uiState
        get() = _uitState.asStateFlow()

    init {
        val articleId = savedStateHandle.get<String>("article_id") ?: ""
        loadArticle(articleId)
    }

    fun loadArticle(articleId: String) {
        viewModelScope.launch(dispatcher) {
            _uitState.update {
                it.copy(
                    isLoading = true
                )
            }

            runCatching {
                articleService.findById(articleId)
            }.onSuccess { articleFlow ->
                articleFlow.collect { article ->
                    _uitState.update {
                        it.copy(
                            article = article,
                            isLoading = false
                        )
                    }
                }
            }.onFailure { throwable ->
                throwable.printStackTrace()
                _uitState.update {
                    it.copy(
                        error = throwable.message
                    )
                }
            }
        }
    }
}