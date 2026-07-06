package com.bookshare.app.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.bookshare.app.ui.bookDetails.BookDetailsScreen
import com.bookshare.app.ui.home.HomeScreen
import com.bookshare.app.ui.login.LoginScreen
import com.bookshare.app.ui.register.RegisterScreen
import com.bookshare.app.ui.splash.SplashScreen


@Composable
fun AppNavigation() {

    val  navController = rememberNavController()
    NavHost(navController =  navController , startDestination = Screen.Splash.route)
    {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Login.route) {
            LoginScreen(navController)
        }

        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }

        composable(Screen.Home.route) {
            HomeScreen(navController)
        }

        composable(
            Screen.BookDetails.route,
            arguments = listOf(
            navArgument("bookId"){ type = NavType.IntType}
            )
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getInt("bookId") ?: 0
            Log.d("AppNavigation", "Book ID = ${bookId}")
            BookDetailsScreen(bookId)
        }

    }
}