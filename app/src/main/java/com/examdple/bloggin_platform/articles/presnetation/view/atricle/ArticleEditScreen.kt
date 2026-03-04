package com.examdple.bloggin_platform.articles.presnetation.view.atricle

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import com.examdple.bloggin_platform.Destinations
import com.examdple.bloggin_platform.R
import com.examdple.bloggin_platform.articles.domain.model.Article
import com.examdple.bloggin_platform.articles.presnetation.state.article.EditArticleScreenState
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.EditArticleViewModel

@Composable
fun ArticleEditScreen(
    viewModel: EditArticleViewModel,
    uiState: EditArticleScreenState,
    modifier: Modifier = Modifier,
    navController: NavHostController,
) {
    LazyColumn(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(horizontal = dimensionResource(R.dimen.medium))
    ) {
        item {
            TextField(
                value = uiState.title,
                onValueChange = viewModel::onTitleChange,
                label = { Text("Title") },
                placeholder = { Text("Enter article title") },
                singleLine = true,
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.fillMaxWidth(),
                isError = !uiState.titleError.isNullOrBlank(),
                supportingText = { uiState.titleError?.let { Text(uiState.titleError) } }
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.medium)))
            TextField(
                value = uiState.content,
                onValueChange = viewModel::onContentChange,
                label = { Text("Content") },
                placeholder = { Text("Enter article content") },
                shape = MaterialTheme.shapes.small,
                maxLines = 20,
                modifier = Modifier.fillMaxWidth(),
                isError = !uiState.contentError.isNullOrBlank(),
                supportingText = { uiState.contentError?.let { Text(uiState.contentError) } }
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.medium)))
            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = {
                        viewModel.updateArticle(
                            Article(
                                id = uiState.id,
                                title = uiState.title,
                                content = uiState.content
                            )
                        )
                        navController.navigate(
                            Destinations.HOME.route
                        )
                    },
                    enabled = uiState.titleError.isNullOrEmpty() && uiState.contentError.isNullOrEmpty(),
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(stringResource(R.string.save))
                }
            }
        }
    }
}