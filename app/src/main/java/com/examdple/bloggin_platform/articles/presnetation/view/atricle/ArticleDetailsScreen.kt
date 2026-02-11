package com.examdple.bloggin_platform.articles.presnetation.view.atricle

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import com.examdple.bloggin_platform.R
import com.examdple.bloggin_platform.articles.presnetation.state.article.ArticleDetailsScreenState

@Composable
fun ArticleDetailsScreen(
    uiState: ArticleDetailsScreenState,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.padding(horizontal = dimensionResource(R.dimen.medium))
    ) {
        item {
            uiState.article?.let { article ->
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(
                    modifier = Modifier.height(dimensionResource(R.dimen.small))
                )
                Text(
                    text = article.content,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}