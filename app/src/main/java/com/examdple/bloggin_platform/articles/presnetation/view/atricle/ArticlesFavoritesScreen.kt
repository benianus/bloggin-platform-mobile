package com.examdple.bloggin_platform.articles.presnetation.view.atricle

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.examdple.bloggin_platform.articles.presnetation.state.article.ArticlesScreenState
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.FavoriteArticlesViewModel

@Composable
fun ArticlesFavoriteScreen(
    viewModel: FavoriteArticlesViewModel,
    uiState: ArticlesScreenState,
    modifier: Modifier = Modifier,
    onClickArticle: (String) -> Unit
) {
    ArticlesItemsList(
        uiState = uiState,
        modifier = modifier,
        onClickArticle = onClickArticle,
    )
}