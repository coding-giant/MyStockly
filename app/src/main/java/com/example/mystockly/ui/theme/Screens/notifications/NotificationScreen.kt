package com.example.mystockly.ui.theme.Screens.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.mystockly.Navigation.ROUTE_ADDPRODUCT
import com.example.mystockly.Navigation.ROUTE_HOMESCREEN
import com.example.mystockly.Navigation.ROUTE_LISTPRODUCT
import com.example.mystockly.Navigation.ROUTE_NOTIFICATION

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationScreen(navController: NavHostController) {
    val gradientBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFF76FF03), Color(0xFF42A5F5))
    )

    val navItems = listOf("Home", "Add Product", "Products", "About Us")
    val navIcons = listOf(
        Icons.Default.Home,
        Icons.Default.ShoppingCart,
        Icons.AutoMirrored.Filled.List,
        Icons.Default.Notifications
    )
    val navRoutes = listOf(ROUTE_HOMESCREEN, ROUTE_ADDPRODUCT, ROUTE_LISTPRODUCT, ROUTE_NOTIFICATION)
    var selectedIndex by remember { mutableStateOf(3) } // Notifications tab pre-selected

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "About MyStockly",
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6536CE)),
                navigationIcon = {
                    IconButton(onClick = { navController.navigate(ROUTE_HOMESCREEN) }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF651FFF),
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
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradientBrush)
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "MyStockly",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1976D2)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Founded in 2022, MyStockly is a trusted company specializing in the importation of all types of burners including HR, COSCO, SUNBURNER, KOT, and Pipes.",
                        fontSize = 16.sp,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "We are located at Nyamakima, Ngumba House, Ground Floor, Room 0067.",
                        fontSize = 16.sp,
                        color = Color.DarkGray
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NotificationScreenPreview() {
    NotificationScreen(rememberNavController())
}
