package id.uii.pab.kantinkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.uii.pab.kantinkampus.ui.MenuDetailScreen
import id.uii.pab.kantinkampus.ui.MenuListScreen
import id.uii.pab.kantinkampus.ui.MenuViewModel
import id.uii.pab.kantinkampus.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                KantinApp()
            }
        }
    }
}

@Composable
fun KantinApp() {
    val navController = rememberNavController()
    val viewModel: MenuViewModel = viewModel()

    LaunchedEffect(Unit) {
        viewModel.loadMenus()
    }

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            MenuListScreen(
                menus = viewModel.menus,
                isLoading = viewModel.isLoading,
                onMenuClick = { id ->
                    navController.navigate("detail/$id")
                },
                onRefresh = {
                    viewModel.loadMenus()
                }
            )
        }
        composable("detail/{menuId}") { backStackEntry ->
            val menuId = backStackEntry.arguments?.getString("menuId")?.toIntOrNull() ?: 0
            val selectedMenu = viewModel.getMenuById(menuId)
            MenuDetailScreen(
                menu = selectedMenu,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}