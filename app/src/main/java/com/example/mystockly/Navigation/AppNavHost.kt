package com.example.mystockly.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mystockly.ui.theme.Screens.Homescreen.HomeScreen
import com.example.mystockly.ui.theme.Screens.Login.LoginScreen
import com.example.mystockly.ui.theme.Screens.Products.AddProductScreen
import com.example.mystockly.ui.theme.Screens.Products.ProductListScreen
import com.example.mystockly.ui.theme.Screens.Products.ReportScreen
import com.example.mystockly.ui.theme.Screens.Products.SellProductScreen
import com.example.mystockly.ui.theme.Screens.Products.UpdateProductScreen
//import com.example.mystockly.ui.theme.Screens.Products.AddProductScreen
import com.example.mystockly.ui.theme.Screens.Register.RegisterScreen
import com.example.mystockly.ui.theme.Screens.Splash.SplashScreen
import com.example.mystockly.ui.theme.Screens.notifications.NotificationScreen

@Composable
fun  AppNavHost(
    modifier: Modifier=Modifier,
    navController: NavHostController= rememberNavController(),
    startDestination:String= ROUTE_SPLASH
){
    NavHost(
        navController=navController,
        modifier=modifier,
        startDestination=startDestination)
    {
        composable(ROUTE_SPLASH){
            SplashScreen(navController)
        }
        composable(ROUTE_REGISTER){
            RegisterScreen(navController)
        }
        composable(ROUTE_LOGIN){
            LoginScreen(navController)
        }
        composable(ROUTE_HOMESCREEN) {
            HomeScreen(navController)
        }
        composable(ROUTE_ADDPRODUCT) {
            AddProductScreen(navController)
        }
        composable(ROUTE_LISTPRODUCT) {
            ProductListScreen(navController)
        }
        composable (ROUTE_NOTIFICATION){
            NotificationScreen(navController)
        }
        // Navigation setup
        composable("$ROUTE_UPDATEPRODUCT/{productId}") { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            UpdateProductScreen(navController, productId)



    }
        composable("$ROUTE_SELLPRODUCT/{productId}") { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            SellProductScreen(navController, productId)
        }
        composable(ROUTE_REPORT) {
            ReportScreen(navController)
        }




    }

}