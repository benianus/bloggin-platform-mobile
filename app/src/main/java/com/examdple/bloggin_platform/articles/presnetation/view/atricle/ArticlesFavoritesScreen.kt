package com.examdple.bloggin_platform.articles.presnetation.view.atricle

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    favoriteArticlesViewModel: FavoriteArticlesViewModel,
    articlesViewModel: ArticlesViewModel,
    uiState: ArticlesScreenState,
    modifier: Modifier = Modifier,
    onClickArticle: (String) -> Unit,
) {
    var showDialog by remember { mutableStateOf(false) }
    
    ArticlesItemsList(
        uiState = uiState,
        modifier = modifier,
        onClickArticle = onClickArticle,
        onFavoriteClick = articlesViewModel::toggleArticleAsFavorite,
        onDeleteArticle = {
            articlesViewModel.changeCurrentArticle(it)
            showDialog = true
        },
        onEditArticle = { articleId ->
            navController.navigate(route = "${Routes.ARTICLE_EDIT_SCREEN.name}/${articleId}")
        }
    )


    when {
        showDialog -> {
            AlertDialogItem(
                icon = painterResource(R.drawable.baseline_delete_24),
                contentDescription = "delete",
                title = "Alert!",
                text = "Are you sure?",
                onConfirm = {
                    showDialog = false
                    articlesViewModel.deleteArticle(uiState.article)
                },
                onDismiss = {
                    showDialog = false
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }

}