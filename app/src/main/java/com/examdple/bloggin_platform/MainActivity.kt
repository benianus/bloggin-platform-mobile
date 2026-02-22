@file:OptIn(ExperimentalMaterial3Api::class)

package com.examdple.bloggin_platform

import android.os.Bundle
import android.util.Log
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
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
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
import com.examdple.bloggin_platform.articles.presnetation.viewModel.auth.LoginViewModel
import com.examdple.bloggin_platform.core.theme.BloggingPlatformTheme
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.compose.viewmodel.koinViewModel
import kotlin.math.log

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    val loginViewModel: LoginViewModel by viewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BloggingPlatformTheme {

                val navController = rememberNavController()
                val navBarStartDestination = Destinations.HOME
                val startDestination = Routes.LOGIN_SCREEN
                val navBackStackEntry
                        by navController.currentBackStackEntryAsState()
                val isHomeScreen =
                    navBackStackEntry?.destination?.route == navBarStartDestination.route
                val isFavoritesScreen =
                    navBackStackEntry?.destination?.route == Destinations.FAVORITES.route
                val isCreateScreen =
                    navBackStackEntry?.destination?.route == Routes.ARTICLE_CREATE_SCREEN.name
                val isLoginScreen =
                    navBackStackEntry?.destination?.route == Routes.LOGIN_SCREEN.name

                Scaffold(
                    topBar = {
                        if (!isLoginScreen) ArticlesTopAppBar(
                            navController = navController,
                            isHomeScreen = isHomeScreen,
                            isCreateScreen = isCreateScreen
                        )
                    },
                    bottomBar = {
                        if (!isLoginScreen) ArticlesNavigationBar(
                            navController = navController,
                            isHomeScreen = isHomeScreen,
                            isFavoritesScreen = isFavoritesScreen,
                            startDestination = navBarStartDestination,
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
    modifier: Modifier = Modifier,
) {
    var selectedIndex by remember { mutableIntStateOf(startDestination.ordinal) }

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
                        navController.navigate(Routes.LOGIN_SCREEN.name)
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_logout_24),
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
    startDestination: Routes,
    modifier: Modifier = Modifier
) {
    val loginViewModel = koinViewModel<LoginViewModel>()
    val loginScreenUiState by loginViewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = startDestination.name
    ) {
        Destinations.entries.forEach { destination ->
            composable(destination.route) {
                val articlesViewModel: ArticlesViewModel = koinViewModel()
                val articlesScreenUiState by articlesViewModel.uiState.collectAsState()
                when (destination) {
                    Destinations.HOME -> {
                        ArticlesScreen(
                            navController = navController,
                            viewModel = articlesViewModel,
                            uiState = articlesScreenUiState,
                            modifier = modifier,
                        ) { articleId ->
                            navController.navigate(
                                route = "${Routes.ARTICLE_DETAILS_SCREEN.name}/${articleId}"
                            )
                        }
                    }

                    Destinations.FAVORITES -> {
                        val favoriteArticlesViewModel: FavoriteArticlesViewModel = koinViewModel()
                        val favoriteArticlesScreenUiState by favoriteArticlesViewModel.uiState.collectAsState()

                        ArticlesFavoriteScreen(
                            navController = navController,
                            viewModel = favoriteArticlesViewModel,
                            articlesViewModel = articlesViewModel,
                            uiState = favoriteArticlesScreenUiState,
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
            val articleDetailsViewModel: ArticleDetailsViewModel = koinViewModel()
            val articleDetailsScreenUiState by articleDetailsViewModel.uiState.collectAsState()

            ArticleDetailsScreen(
                uiState = articleDetailsScreenUiState,
                modifier = modifier
            )
        }

        composable(Routes.ARTICLE_CREATE_SCREEN.name) {
            val createArticleViewModel = koinViewModel<CreateArticleViewModel>()
            val createArticleScreenUiState by createArticleViewModel.uiState.collectAsState()

            ArticleCreateScreen(
                navController = navController,
                viewModel = createArticleViewModel,
                uiState = createArticleScreenUiState,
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
            val editArticleViewModel = koinViewModel<EditArticleViewModel>()
            val editArticleScreenUiState by editArticleViewModel.uiState.collectAsState()

            ArticleEditScreen(
                navController = navController,
                viewModel = editArticleViewModel,
                uiState = editArticleScreenUiState,
                modifier = modifier
            )
        }

        composable(Routes.LOGIN_SCREEN.name) {
            LoginScreen(
                navController = navController,
                viewModel = loginViewModel,
                uiState = loginScreenUiState,
                modifier = modifier
            )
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

