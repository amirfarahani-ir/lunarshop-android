package com.lunarshop.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.lunarshop.app.ui.screens.auth.LoginScreen
import com.lunarshop.app.ui.screens.auth.RegisterScreen
import com.lunarshop.app.ui.screens.cart.CartScreen
import com.lunarshop.app.ui.screens.categories.CategoriesScreen
import com.lunarshop.app.ui.screens.checkout.CheckoutScreen
import com.lunarshop.app.ui.screens.home.HomeScreen
import com.lunarshop.app.ui.screens.orders.OrdersScreen
import com.lunarshop.app.ui.screens.product.ProductDetailScreen
import com.lunarshop.app.ui.screens.products.ProductsScreen
import com.lunarshop.app.ui.screens.profile.ProfileScreen

data class BottomNavItem(
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val label: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LunarShopNavigation() {
    val navController = rememberNavController()
    
    val bottomNavItems = listOf(
        BottomNavItem(Screen.Home.route, Icons.Default.Home, "خانه"),
        BottomNavItem(Screen.Categories.route, Icons.Default.Category, "دسته‌بندی"),
        BottomNavItem(Screen.Cart.route, Icons.Default.ShoppingCart, "سبد خرید"),
        BottomNavItem(Screen.Profile.route, Icons.Default.Person, "پروفایل")
    )
    
    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            
            NavigationBar {
                bottomNavItems.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToCategory = { categoryId ->
                        navController.navigate(Screen.Products.createRoute(categoryId))
                    },
                    onNavigateToProduct = { productId ->
                        navController.navigate(Screen.ProductDetail.createRoute(productId))
                    }
                )
            }
            
            composable(Screen.Categories.route) {
                CategoriesScreen(
                    onCategoryClick = { categoryId ->
                        navController.navigate(Screen.Products.createRoute(categoryId))
                    }
                )
            }
            
            composable(
                route = Screen.Products.route,
                arguments = listOf(
                    navArgument("categoryId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: 0
                ProductsScreen(
                    categoryId = categoryId,
                    onProductClick = { productId ->
                        navController.navigate(Screen.ProductDetail.createRoute(productId))
                    },
                    onBackClick = { navController.popBackStack() }
                )
            }
            
            composable(
                route = Screen.ProductDetail.route,
                arguments = listOf(
                    navArgument("productId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val productId = backStackEntry.arguments?.getInt("productId") ?: 0
                ProductDetailScreen(
                    productId = productId,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToCart = { navController.navigate(Screen.Cart.route) }
                )
            }
            
            composable(Screen.Cart.route) {
                CartScreen(
                    onNavigateToCheckout = { navController.navigate(Screen.Checkout.route) },
                    onNavigateToProduct = { productId ->
                        navController.navigate(Screen.ProductDetail.createRoute(productId))
                    }
                )
            }
            
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onNavigateToOrders = { navController.navigate(Screen.Orders.route) },
                    onNavigateToLogin = { navController.navigate(Screen.Login.route) }
                )
            }
            
            composable(Screen.Checkout.route) {
                CheckoutScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onOrderSuccess = { orderId ->
                        navController.navigate(Screen.Orders.route) {
                            popUpTo(Screen.Home.route)
                        }
                    }
                )
            }
            
            composable(Screen.Login.route) {
                LoginScreen(
                    onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                    onNavigateBack = { navController.popBackStack() },
                    onLoginSuccess = {
                        navController.popBackStack()
                    }
                )
            }
            
            composable(Screen.Register.route) {
                RegisterScreen(
                    onNavigateToLogin = {
                        navController.popBackStack()
                        navController.navigate(Screen.Login.route)
                    },
                    onNavigateBack = { navController.popBackStack() },
                    onRegisterSuccess = {
                        navController.popBackStack(Screen.Profile.route, inclusive = false)
                    }
                )
            }
            
            composable(Screen.Orders.route) {
                OrdersScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onOrderClick = { orderId ->
                        // For future order detail screen
                    }
                )
            }
        }
    }
}
