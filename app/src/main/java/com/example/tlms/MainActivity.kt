package com.example.tlms

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.tlms.ui.theme.TLMSTheme
import com.example.tlms.viewmodel.CourseViewModel
import com.example.tlms.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TLMSTheme {
                TLMSApp()
            }
        }
    }
}

sealed class BottomNavItem(val route: String, val label: String, val icon: @Composable () -> Unit) {
    object Home : BottomNavItem("home", "Главная", { Icon(Icons.Default.Home, contentDescription = null) })
    object Learn : BottomNavItem("learn", "Обучение", { Icon(Icons.Default.School, contentDescription = null) })
    object Profile : BottomNavItem("profile", "Профиль", { Icon(Icons.Default.Person, contentDescription = null) })
    object Payments : BottomNavItem("payments", "Платежи", { Icon(Icons.Default.ShoppingCart, contentDescription = null) })
}

@Composable
fun TLMSApp() {
    val navController = rememberNavController()
    val items = listOf(BottomNavItem.Home, BottomNavItem.Learn, BottomNavItem.Payments, BottomNavItem.Profile)
    val viewModel: CourseViewModel = viewModel()

    Scaffold(
        bottomBar = { BottomBar(navController, items) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Home.route) { HomeScreen(navController) }
            composable(BottomNavItem.Learn.route) { LearningScreen(navController, viewModel) }
            composable("course/{courseId}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("courseId") ?: ""
                CourseDetailScreen(navController, viewModel, id)
            }
            composable("lesson/{courseId}/{moduleIndex}") { backStackEntry ->
                val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
                val moduleIndex = backStackEntry.arguments?.getString("moduleIndex")?.toIntOrNull() ?: 0
                LessonScreen(navController, viewModel, courseId, moduleIndex)
            }
            composable(BottomNavItem.Payments.route) { PaymentsScreen(navController, viewModel) }
            composable("payment/{courseId}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("courseId") ?: ""
                CoursePaymentScreen(navController, viewModel, id)
            }
            composable(BottomNavItem.Profile.route) { ProfileScreen() }
        }
    }
}

@Composable
private fun BottomBar(navController: NavHostController, items: List<BottomNavItem>) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
        items.forEach { item ->
            val selected = currentRoute?.startsWith(item.route) == true
            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = item.icon,
                label = { Text(item.label) }
            )
        }
    }
}

