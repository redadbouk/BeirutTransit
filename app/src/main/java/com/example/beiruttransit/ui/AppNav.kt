package com.example.beiruttransit.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNav() {
    val navController = rememberNavController()
    val viewModel: TransitViewModel = viewModel()
    val route = navController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = route == "planner",
                    onClick = { goTo(navController, "planner") },
                    icon = { Icon(Icons.Default.Search, contentDescription = null) },
                    label = { Text("Planner") }
                )
                NavigationBarItem(
                    selected = route == "saved",
                    onClick = { goTo(navController, "saved") },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                    label = { Text("Saved") }
                )
                NavigationBarItem(
                    selected = route == "lines" || route == "detail/{id}",
                    onClick = { goTo(navController, "lines") },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
                    label = { Text("Lines") }
                )
            }
        }
    ) { padding ->
        val screenModifier = Modifier.padding(padding)

        NavHost(navController = navController, startDestination = "planner") {
            composable("planner") {
                PlannerScreen(viewModel, screenModifier)
            }
            composable("saved") {
                SavedScreen(viewModel, screenModifier)
            }
            composable("lines") {
                LinesScreen(
                    viewModel = viewModel,
                    onOpenLine = { index -> navController.navigate("detail/$index") },
                    modifier = screenModifier
                )
            }
            composable("detail/{id}") { entry ->
                LineDetailScreen(
                    viewModel = viewModel,
                    lineIndex = entry.arguments?.getString("id")?.toInt() ?: 0,
                    onBack = { navController.popBackStack() },
                    modifier = screenModifier
                )
            }
        }
    }
}

fun goTo(navController: NavController, route: String) {
    navController.navigate(route) {
        popUpTo("planner")
        launchSingleTop = true
    }
}
