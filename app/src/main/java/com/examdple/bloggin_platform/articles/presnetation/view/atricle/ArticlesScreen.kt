@file:OptIn(ExperimentalMaterial3Api::class)

package com.examdple.bloggin_platform.articles.presnetation.view.atricle

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.examdple.bloggin_platform.R
import com.examdple.bloggin_platform.Routes
import com.examdple.bloggin_platform.articles.domain.model.Article
import com.examdple.bloggin_platform.articles.presnetation.state.article.ArticlesScreenState
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.ArticlesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticlesScreen(
    navController: NavHostController,
    viewModel: ArticlesViewModel,
    uiState: ArticlesScreenState,
    modifier: Modifier = Modifier,
    onClickArticle: (String) -> Unit,
) {

    ArticlesItemsList(
        uiState = uiState,
        modifier = modifier,
        onClickArticle = onClickArticle,
        onDeleteArticle = {
            viewModel.changeCurrentArticle(it)
            viewModel.changeShowDialogState(true)
        },
        onEditArticle = { articleId ->
            navController.navigate(route = "${Routes.ARTICLE_EDIT_SCREEN.name}/${articleId}")
        },
        onFavoriteClick = viewModel::toggleArticleAsFavorite
    )

    AlertDialogController(uiState, viewModel)
}

@Composable
fun AlertDialogController(
    uiState: ArticlesScreenState,
    viewModel: ArticlesViewModel
) {
    when {
        uiState.showDialog -> {
            AlertDialogItem(
                icon = painterResource(R.drawable.baseline_delete_24),
                contentDescription = "delete",
                title = "Alert!",
                text = "Are you sure?",
                onConfirm = {
                    viewModel.changeShowDialogState(false)
                    viewModel.deleteArticle(uiState.article)
                },
                onDismiss = { viewModel.changeShowDialogState(false) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun ArticlesItemsList(
    uiState: ArticlesScreenState,
    modifier: Modifier = Modifier,
    onClickArticle: (String) -> Unit,
    onDeleteArticle: (Article) -> Unit = {},
    onEditArticle: (String) -> Unit = {},
    onFavoriteClick: (Article) -> Unit = {}
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        if (uiState.isLoading) CircularProgressIndicator()

        LazyColumn {
            items(uiState.articles) {
                ArticleItem(
                    article = it,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(dimensionResource(R.dimen.small)),
                    onClickArticle = onClickArticle,
                    onDeleteArticle = onDeleteArticle,
                    onEditArticle = onEditArticle,
                    onFavoriteClick = onFavoriteClick,
                )
            }
        }
    }
}

@Composable
private fun ArticleItem(
    article: Article,
    modifier: Modifier = Modifier,
    onClickArticle: (String) -> Unit = {},
    onDeleteArticle: (Article) -> Unit = {},
    onEditArticle: (String) -> Unit = {},
    onFavoriteClick: (Article) -> Unit = {}
) {
    Card(
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = modifier.clickable { onClickArticle(article.id) }
    ) {
        Row() {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(R.dimen.small))
                    .weight(0.8f)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                ) {
                    Text(
                        text = "DESIGN",
                        modifier = Modifier.weight(0.2f),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = article.publishedAt,
                        modifier = Modifier.weight(0.8f),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.small)))
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.small)))
                Text(
                    text = article.content,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .weight(0.2f)
            ) {
                FavoriteIcon(
                    article = article,
                    modifier = Modifier
                        .padding(dimensionResource(R.dimen.small)),
                    onFavoriteClick = onFavoriteClick
                )
                EditButton(onEditArticle, article)
                DeleteButton(onDeleteArticle, article)
            }
        }
    }
}

@Composable
private fun DeleteButton(
    onDeleteArticle: (Article) -> Unit,
    article: Article
) {
    IconButton(
        onClick = {
            onDeleteArticle(article)
        },
        modifier = Modifier
            .padding(dimensionResource(R.dimen.small))
    ) {
        Icon(
            painter = painterResource(R.drawable.baseline_delete_24),
            contentDescription = "delete",
            tint = MaterialTheme.colorScheme.error
        )
    }
}

@Composable
fun AlertDialogItem(
    icon: Painter,
    contentDescription: String,
    title: String,
    text: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier
) {
    AlertDialog(
        icon = { Icon(painter = icon, contentDescription = contentDescription) },
        title = { Text(title) },
        text = { Text(text) },
        onDismissRequest = { onDismiss() },
        confirmButton = { TextButton(onClick = { onConfirm() }) { Text("Confirm") } },
        dismissButton = { TextButton(onClick = { onDismiss() }) { Text("Cancel") } },
        shape = MaterialTheme.shapes.medium,
        modifier = modifier
    )
}

@Composable
private fun EditButton(
    onEditArticle: (String) -> Unit,
    article: Article
) {
    IconButton(
        onClick = {
            onEditArticle(article.id)
        },
        modifier = Modifier
            .padding(dimensionResource(R.dimen.small))
    ) {
        Icon(
            painter = painterResource(R.drawable.baseline_edit_24),
            contentDescription = "delete"
        )
    }
}

@Composable
private fun FavoriteIcon(
    article: Article,
    modifier: Modifier = Modifier,
    onFavoriteClick: (Article) -> Unit = {},
) {
    if (article.isFavorite) {
        IconButton(onClick = { onFavoriteClick(article) }) {
            Icon(
                painter = painterResource(R.drawable.baseline_favorite_24),
                contentDescription = "favorite",
                modifier = modifier
            )
        }
    } else {
        IconButton(onClick = { onFavoriteClick(article) }) {
            Icon(
                painter = painterResource(R.drawable.outline_favorite_24),
                contentDescription = "favorite",
                modifier = modifier
            )
        }
    }
}