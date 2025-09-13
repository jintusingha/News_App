package com.jintu.news_app.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import java.net.URLDecoder

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "news_list") {
        composable("news_list") {
            NewsScreen(navController = navController)
        }

        composable(
            "news_detail/{articleUrl}",
            arguments = listOf(navArgument("articleUrl") { type = NavType.StringType })
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("articleUrl")?.let {
                URLDecoder.decode(it, "UTF-8")
            }
            if (url != null) {
                NewsDetailScreen(
                    articleUrl = url,
                    navController = navController
                )
            } else {

                navController.navigateUp()
            }
        }
    }
}