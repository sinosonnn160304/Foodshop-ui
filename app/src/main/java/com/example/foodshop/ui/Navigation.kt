package com.example.foodshop.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.foodshop.ui.screens.CategoriesScreen
import com.example.foodshop.ui.screens.CartScreen
import com.example.foodshop.ui.screens.CheckoutScreen
import com.example.foodshop.ui.screens.LoginScreen
import com.example.foodshop.ui.screens.ProductDetailsScreen
import com.example.foodshop.ui.screens.ProductsScreen
import com.example.foodshop.ui.screens.RegisterScreen
import com.example.foodshop.ui.screens.ReviewProductScreen
import com.example.foodshop.ui.screens.SplashScreen

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Categories : Screen("categories")
    object Products : Screen("products/{categoryId}/{categoryName}") {
        fun createRoute(categoryId: Int, categoryName: String) =
            "products/$categoryId/$categoryName"
    }
    object ProductDetails : Screen("product-details/{productId}/{categoryId}") {
        fun createRoute(productId: Int, categoryId: Int) =
            "product-details/$productId/$categoryId"
    }
    object ReviewProduct : Screen("review-product/{productId}/{productName}") {
        fun createRoute(productId: Int, productName: String) =
            "review-product/$productId/$productName"
    }
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
}

@Composable
fun FoodShopNavigation() {
    val navController = rememberNavController()
    val cartViewModel: com.example.foodshop.viewmodel.CartViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val authViewModel: com.example.foodshop.viewmodel.AuthViewModel = androidx.lifecycle.viewmodel.compose.viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Categories.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                viewModel = authViewModel,
                onRegisterSuccess = {
                    navController.navigate(Screen.Categories.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Splash.route) {
            SplashScreen(
                onOrderNowClick = {
                    navController.navigate(Screen.Categories.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onDismissClick = {
                    navController.navigate(Screen.Categories.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Categories.route) {
            CategoriesScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onCategoryClick = { category ->
                    navController.navigate(
                        Screen.Products.createRoute(category.id, category.name)
                    )
                }
            )
        }

        composable(
            route = Screen.Products.route,
            arguments = listOf(
                navArgument("categoryId") { type = NavType.IntType },
                navArgument("categoryName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: 1
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: "Products"

            ProductsScreen(
                categoryId = categoryId,
                categoryName = categoryName,
                cartViewModel = cartViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onProductClick = { product ->
                    navController.navigate(
                        Screen.ProductDetails.createRoute(product.id, product.categoryId)
                    )
                },
                onCartClick = {
                    navController.navigate(Screen.Cart.route)
                }
            )
        }

        composable(
            route = Screen.ProductDetails.route,
            arguments = listOf(
                navArgument("productId") { type = NavType.IntType },
                navArgument("categoryId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 1
            val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: 1

            ProductDetailsScreen(
                productId = productId,
                categoryId = categoryId,
                cartViewModel = cartViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onNavigateToReview = { prodId, prodName ->
                    navController.navigate(
                        Screen.ReviewProduct.createRoute(prodId, prodName)
                    )
                }
            )
        }

        composable(
            route = Screen.ReviewProduct.route,
            arguments = listOf(
                navArgument("productId") { type = NavType.IntType },
                navArgument("productName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 1
            val productName = backStackEntry.arguments?.getString("productName") ?: "Product"

            ReviewProductScreen(
                productId = productId,
                productName = productName,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Cart.route) {
            CartScreen(
                viewModel = cartViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onCheckoutClick = {
                    navController.navigate(Screen.Checkout.route)
                }
            )
        }

        composable(Screen.Checkout.route) {
            CheckoutScreen(
                viewModel = cartViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onOrderPlaced = { orderId ->
                    navController.navigate(Screen.Categories.route) {
                        popUpTo(Screen.Categories.route) { inclusive = false }
                    }
                }
            )
        }
    }
}
