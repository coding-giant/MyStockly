package com.example.mystockly.ui.theme.Screens.Homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.mystockly.Data.AuthViewModel
import com.example.mystockly.Navigation.ROUTE_ADDPRODUCT
import com.example.mystockly.Navigation.ROUTE_HOMESCREEN
import com.example.mystockly.Navigation.ROUTE_LISTPRODUCT
import com.example.mystockly.Navigation.ROUTE_NOTIFICATION
import com.example.mystockly.Navigation.ROUTE_REPORT

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController) {

    val navItems = listOf("Home", "Add Product", "Products", "About Us")
    val navIcons = listOf(
        Icons.Default.Home,
        Icons.Default.ShoppingCart,
        Icons.AutoMirrored.Filled.List,
        Icons.Default.Notifications
    )
    val navRoutes = listOf(ROUTE_HOMESCREEN, ROUTE_ADDPRODUCT, ROUTE_LISTPRODUCT, ROUTE_NOTIFICATION)
    var selectedIndex by remember { mutableStateOf(0) }

    val context = LocalContext.current
    val authViewModel = AuthViewModel(navController, context)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
                actions = {
                    IconButton(onClick = {}) { Icon(Icons.Default.Search, null) }
                    IconButton(onClick = {}) { Icon(Icons.Default.Settings, null) }
                    TextButton(onClick = { authViewModel.logout() }) {
                        Text("Logout", color = Color.White)
                    }
                },
                modifier = Modifier.background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFF6A11CB), Color(0xFF2575FC)) // purple → blue
                    )
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF2575FC),
                contentColor = Color.White
            ) {
                navItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(navIcons[index], contentDescription = item) },
                        label = { Text(item, color = Color.White) },
                        selected = selectedIndex == index,
                        onClick = {
                            selectedIndex = index
                            if (index < navRoutes.size) {
                                navController.navigate(navRoutes[index]) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            HomeCard(
                title = "Add Product",
                description = "Quickly register a new product",
                icon = Icons.Default.ShoppingCart,
                gradient = Brush.horizontalGradient(
                    listOf(Color(0xFF6A11CB), Color(0xFF8E24AA)) // Purple shades
                ),
                onclick = { navController.navigate(ROUTE_ADDPRODUCT) }
            )
            HomeCard(
                title = "View Products",
                description = "Browse and manage all products",
                icon = Icons.Default.List,
                gradient = Brush.horizontalGradient(
                    listOf(Color(0xFF2575FC), Color(0xFF42A5F5)) // Blue shades
                ),
                onclick = { navController.navigate(ROUTE_LISTPRODUCT) }
            )
            HomeCard(
                title = "View Reports",
                description = "View all products Moved to Shop and the summary",
                icon = Icons.Default.DateRange,
                gradient = Brush.horizontalGradient(
                    listOf(Color(0xFF77FC25), Color(0xFF42A5F5)) // Blue shades
                ),
                onclick = { navController.navigate(ROUTE_REPORT) }
            )
        }
    }
}

@Composable
fun HomeCard(
    title: String,
    description: String,
    icon: ImageVector,
    gradient: Brush,
    onclick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .clickable { onclick() },
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .background(gradient)
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
                modifier = Modifier.fillMaxSize()
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = Color.White,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = description,
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(rememberNavController())
}
