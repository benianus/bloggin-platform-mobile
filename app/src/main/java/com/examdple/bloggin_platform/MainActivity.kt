@file:OptIn(ExperimentalMaterial3Api::class)

package com.examdple.bloggin_platform

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.examdple.bloggin_platform.articles.presnetation.view.atricle.ArticleCreateScreen
import com.examdple.bloggin_platform.articles.presnetation.view.atricle.ArticleDetailsScreen
import com.examdple.bloggin_platform.articles.presnetation.view.atricle.ArticleEditScreen
import com.examdple.bloggin_platform.articles.presnetation.view.atricle.ArticlesFavoriteScreen
import com.examdple.bloggin_platform.articles.presnetation.view.atricle.ArticlesScreen
import com.examdple.bloggin_platform.articles.presnetation.view.auth.LoginScreen
import com.examdple.bloggin_platform.articles.presnetation.view.auth.RegisterScreen
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.ArticleDetailsViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.ArticlesViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.CreateArticleViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.EditArticleViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.FavoriteArticlesViewModel
import com.examdple.bloggin_platform.core.theme.BloggingPlatformTheme
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BloggingPlatformTheme {
                val navController = rememberNavController()
                val startDestination = Destinations.HOME
                val navBackStackEntry
                        by navController.currentBackStackEntryAsState()
                val isHomeScreen =
                    navBackStackEntry?.destination?.route == startDestination.route
                val isFavoritesScreen =
                    navBackStackEntry?.destination?.route == Destinations.FAVORITES.route
                val isCreateScreen =
                    navBackStackEntry?.destination?.route == Routes.ARTICLE_CREATE_SCREEN.name

                Scaffold(
                    topBar = {
                        ArticlesTopAppBar(
                            navController = navController,
                            isHomeScreen = isHomeScreen,
                            isCreateScreen = isCreateScreen
                        )
                    },
                    bottomBar = {
                        ArticlesNavigationBar(
                            navController = navController,
                            isHomeScreen = isHomeScreen,
                            isFavoritesScreen = isFavoritesScreen,
                            startDestination = startDestination
                        )
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    BloggingPlatformAppNavHost(
                        navController = navController,
                        startDestination = startDestination,
                        modifier = Modifier
                            .padding(
                                top = innerPadding.calculateTopPadding(),
                                bottom = innerPadding.calculateBottomPadding()
                            )
                    )
                }
            }
        }
    }
}

@Composable
fun ArticlesNavigationBar(
    navController: NavHostController,
    isHomeScreen: Boolean,
    isFavoritesScreen: Boolean,
    startDestination: Destinations,
    modifier: Modifier = Modifier
) {
    var selectedIndex by remember { mutableIntStateOf(startDestination.ordinal) }
    var selected by remember { mutableStateOf(false) }

    NavigationBar(
        modifier = modifier,
        windowInsets = NavigationBarDefaults.windowInsets
    ) {
        Destinations.entries.forEachIndexed { index, destination ->
            NavigationBarItem(
                selected = (isHomeScreen || isFavoritesScreen) && (selectedIndex == index),
                onClick = {
                    navController.navigate(route = destination.route)
                    selectedIndex = index
                },
                icon = {
                    Icon(
                        painter = painterResource(destination.icon),
                        contentDescription = destination.contentDescription
                    )
                },
                label = { Text(destination.label) }
            )
        }
    }
}

@Composable
fun ArticlesTopAppBar(
    navController: NavHostController,
    isHomeScreen: Boolean,
    isCreateScreen: Boolean,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Text(stringResource(R.string.articles))
        },
        modifier = Modifier,
        navigationIcon = {
            if (!isHomeScreen) {
                IconButton(
                    onClick = {
                        navController.navigateUp()
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_arrow_back_24),
                        contentDescription = stringResource(R.string.back_to_home)
                    )
                }
            }
        },
        actions = {
            if (!isCreateScreen) {
                /**
                 * add button
                 */
                IconButton(
                    onClick = {
                        navController.navigate(Routes.ARTICLE_CREATE_SCREEN.name)
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_add_24),
                        contentDescription = stringResource(R.string.add_article)
                    )
                }
                /**
                 * search button
                 */
                IconButton(
                    onClick = {

                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_search_24),
                        contentDescription = stringResource(R.string.search)
                    )
                }
            }
        }
    )
}

@Composable
fun BloggingPlatformAppNavHost(
    navController: NavHostController,
    startDestination: Destinations,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination.route
    ) {
        Destinations.entries.forEach { destination ->
            composable(destination.route) {
                val articlesViewModel: ArticlesViewModel = koinViewModel()
                val uiState by articlesViewModel.uiState.collectAsState()
                when (destination) {
                    Destinations.HOME -> {

                        ArticlesScreen(
                            navController = navController,
                            viewModel = articlesViewModel,
                            uiState = uiState,
                            modifier = modifier,
                        ) { articleId ->
                            navController.navigate(
                                route = "${Routes.ARTICLE_DETAILS_SCREEN.name}/${articleId}"
                            )
                        }
                    }

                    Destinations.FAVORITES -> {
                        val viewModel: FavoriteArticlesViewModel = koinViewModel()
                        val uiState by viewModel.uiState.collectAsState()

                        ArticlesFavoriteScreen(
                            navController = navController,
                            viewModel = viewModel,
                            articlesViewModel = articlesViewModel,
                            uiState = uiState,
                            modifier = modifier
                        ) { articleId ->
                            navController.navigate(
                                route = "${Routes.ARTICLE_DETAILS_SCREEN.name}/${articleId}"
                            )
                        }
                    }
                }
            }
        }

        composable(
            route = "${Routes.ARTICLE_DETAILS_SCREEN.name}/{article_id}",
            arguments = listOf(
                navArgument("article_id") {
                    type = NavType.StringType
                }
            )
        ) {
            val viewModel: ArticleDetailsViewModel = koinViewModel()
            val uiState by viewModel.uiState.collectAsState()

            ArticleDetailsScreen(
                uiState = uiState,
                modifier = modifier
            )
        }

        composable(Routes.ARTICLE_CREATE_SCREEN.name) {
            val viewModel = koinViewModel<CreateArticleViewModel>()
            val uiState by viewModel.uiState.collectAsState()

            ArticleCreateScreen(
                navController = navController,
                viewModel = viewModel,
                uiState = uiState,
                modifier = modifier
            )
        }

        composable(
            route = "${Routes.ARTICLE_EDIT_SCREEN.name}/{article_id}",
            arguments = listOf(
                navArgument(
                    name = "article_id"
                ) {
                    type = NavType.StringType
                }
            )
        ) {
            val viewModel = koinViewModel<EditArticleViewModel>()
            val uiState by viewModel.uiState.collectAsState()

            ArticleEditScreen(
                navController = navController,
                viewModel = viewModel,
                uiState = uiState,
                modifier = modifier
            )
        }

        composable(Routes.LOGIN_SCREEN.name) {
            LoginScreen()
        }

        composable(Routes.REGISTER_SCREEN.name) {
            RegisterScreen()
        }
    }
}

enum class Routes(
    val route: String
) {
    ARTICLE_DETAILS_SCREEN("articleDetails"),
    ARTICLE_EDIT_SCREEN("editArticle"),
    ARTICLE_CREATE_SCREEN("createArticle"),
    LOGIN_SCREEN("login"),
    REGISTER_SCREEN("register")
}

enum class Destinations(
    val route: String,
    val label: String,
    val icon: Int,
    val contentDescription: String
) {
    HOME(
        route = "home",
        label = "Home",
        icon = R.drawable.baseline_home_24,
        contentDescription = "home"
    ),
    FAVORITES(
        route = "favorites",
        label = "Favorites",
        icon = R.drawable.baseline_favorite_24,
        contentDescription = "favorites"
    )
}

