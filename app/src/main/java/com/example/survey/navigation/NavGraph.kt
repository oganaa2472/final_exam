package com.example.survey.presentation.navigation

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mynavigationapp.nav.AppNavGraph
import com.example.survey.feature.login.data.local.PreferencesDataSource
import com.example.survey.feature.login.domain.model.User
import com.example.survey.feature.login.ui.screen.LoginScreen
import com.example.survey.navigation.NavRoutes
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

@Preview
@Preview
@Composable
fun NavGraph(startDestination: String? = null) {
    val navController: NavHostController = rememberNavController()
    val context = LocalContext.current
    val auth = PreferencesDataSource(context)
    val user = auth.getUser()
    val existingUser = user.collectAsState(initial = null).value

    val initialRoute = startDestination ?: if (existingUser?.username == "admin" && existingUser.password == "admin") {
        NavRoutes.Home.route
    } else {
        NavRoutes.Login.route
    }
    NavHost(navController = navController, startDestination = initialRoute) {

        composable(NavRoutes.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(NavRoutes.Home.route) {
                        popUpTo(NavRoutes.Login.route) {
                            inclusive = true
                        } // clear login from back stack
                    }
                },
            )
        }
        composable(NavRoutes.Home.route) {
            Scaffold() {
                innerPadding ->
                AppNavGraph(
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }

        // Optional: Tour detail screen
        composable(NavRoutes.TourDetail.route) { backStackEntry ->
            val tourId = backStackEntry.arguments?.getString("id") ?: ""
            // TourDetailScreen(tourId = tourId)
        }
    }
}
