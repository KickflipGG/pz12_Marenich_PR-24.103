package com.example.pz12marenich

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.pz12marenich.navigation.DetailRoute
import com.example.pz12marenich.navigation.FavoritesRoute
import com.example.pz12marenich.navigation.HomeRoute
import com.example.pz12marenich.ui.screens.DetailScreen
import com.example.pz12marenich.ui.screens.FavoritesScreen
import com.example.pz12marenich.ui.screens.HomeScreen
import com.example.pz12marenich.ui.theme.CinemaTheme

/**
 * Точка входа приложения «Кинокаталог».
 *
 * Создан: 17-12-2026
 * Автор: Участник №1
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val darkTheme = isSystemInDarkTheme()
            CinemaTheme(darkTheme = darkTheme) {
                val view = LocalView.current
                if (!view.isInEditMode) {
                    SideEffect {
                        val window = (view.context as Activity).window
                        WindowCompat.getInsetsController(window, view)
                            .isAppearanceLightStatusBars = !darkTheme
                        WindowCompat.getInsetsController(window, view)
                            .isAppearanceLightNavigationBars = !darkTheme
                    }
                }
                Surface(modifier = Modifier.fillMaxSize()) {
                    MovieAppNavHost()
                }
            }
        }
    }
}

/**
 * Навигационный граф приложения с типобезопасными маршрутами.
 * Детальный экран получает movieId из DetailRoute, избранное открывается из TopAppBar.
 *
 * Создан: 17-12-2026
 * Автор: Участник №1
 */
@Composable
fun MovieAppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        composable<HomeRoute> {
            HomeScreen(
                onMovieClick = { movieId ->
                    navController.navigate(DetailRoute(movieId))
                },
                onFavoritesClick = {
                    navController.navigate(FavoritesRoute)
                }
            )
        }

        composable<DetailRoute> { backStackEntry ->
            val route: DetailRoute = backStackEntry.toRoute()
            DetailScreen(
                movieId = route.movieId,
                onBack = { navController.popBackStack() }
            )
        }

        composable<FavoritesRoute> {
            FavoritesScreen(
                onMovieClick = { movieId ->
                    navController.navigate(DetailRoute(movieId))
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
