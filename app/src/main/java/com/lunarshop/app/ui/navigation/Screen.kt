package com.lunarshop.app.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Categories : Screen("categories")
    object Products : Screen("products/{categoryId}") {
        fun createRoute(categoryId: Int) = "products/$categoryId"
    }
    object ProductDetail : Screen("product/{productId}") {
        fun createRoute(productId: Int) = "product/$productId"
    }
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
    object Profile : Screen("profile")
    object Orders : Screen("orders")
    object OrderDetail : Screen("order/{orderId}") {
        fun createRoute(orderId: Int) = "order/$orderId"
    }
    object Login : Screen("login")
    object Register : Screen("register")
    object Search : Screen("search")
}
