package com.examdple.bloggin_platform.articles.presnetation.view.atricle

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import com.examdple.bloggin_platform.R
import com.examdple.bloggin_platform.Routes
import com.examdple.bloggin_platform.articles.presnetation.state.article.ArticlesScreenState
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.ArticlesViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.FavoriteArticlesViewModel

@Composable
fun ArticlesFavoriteScreen(
    navController: NavHostController,
    viewModel: FavoriteArticlesViewModel,
    articlesViewModel: ArticlesViewModel,
    uiState: ArticlesScreenState,
    modifier: Modifier = Modifier,
    onClickArticle: (String) -> Unit,
) {

    ArticlesItemsList(
        uiState = uiState,
        modifier = modifier,
        onClickArticle = onClickArticle,
        onFavoriteClick = {
            articlesViewModel.toggleArticleAsFavorite(it)
        },
        onDeleteArticle = {
            articlesViewModel.changeShowDialogState(true)
            articlesViewModel.deleteArticle(it)
        },
        onEditArticle = { articleId ->
            navController.navigate(route = "${Routes.ARTICLE_EDIT_SCREEN.name}/${articleId}")
        }
    )

    AlertDialogController(uiState, articlesViewModel)

}