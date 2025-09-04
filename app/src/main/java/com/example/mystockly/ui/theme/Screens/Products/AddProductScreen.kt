package com.example.mystockly.ui.theme.Screens.Products

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.mystockly.Data.AuthViewModel
import com.example.mystockly.Data.ProductViewModel
import com.example.mystockly.Navigation.ROUTE_ADDPRODUCT
import com.example.mystockly.Navigation.ROUTE_HOMESCREEN
import com.example.mystockly.Navigation.ROUTE_LISTPRODUCT
import com.example.mystockly.Navigation.ROUTE_NOTIFICATION

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductScreen(navController: NavHostController) {
    val context = LocalContext.current
    val authViewModel = AuthViewModel(navController, context)

    val navItems = listOf("Home", "Add Product", "Products", "About Us")
    val navIcons = listOf(
        Icons.Default.Home,
        Icons.Default.ShoppingCart,
        Icons.AutoMirrored.Filled.List,
        Icons.Default.Notifications
    )
    val navRoutes = listOf(ROUTE_HOMESCREEN, ROUTE_ADDPRODUCT, ROUTE_LISTPRODUCT,
        ROUTE_NOTIFICATION
    )

    var selectedIndex by remember { mutableStateOf(1) } // default to Add Product

    Scaffold(
        // Top AppBar with gradient
        topBar = {
            TopAppBar(
                title = { Text("Add Product", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate(ROUTE_HOMESCREEN) }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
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
                        listOf(Color(0xFF6A11CB), Color(0xFF2575FC)) // Purple → Blue
                    )
                )
            )
        },
        // Bottom Navigation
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
                            navController.navigate(navRoutes[index]) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        // Content
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            var productName by remember { mutableStateOf("") }
            var productQuantity by remember { mutableStateOf("") }
            var productPrice by remember { mutableStateOf("") }

            val productViewModel = ProductViewModel(navController, context)

            Text(
                text = "Register New Product",
                color = Color(0xFF2575FC),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // --- Dropdown for product name ---
            var expanded by remember { mutableStateOf(false) }
            val productOptions = listOf("HR", "COSCO", "KOT", "Pipes", "SunBurner")

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = productName,
                    onValueChange = { }, // Prevent manual typing
                    readOnly = true,
                    label = { Text("Product Name") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    productOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                productName = option
                                expanded = false
                            }
                        )
                    }
                }
            }


            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = productQuantity,
                onValueChange = { productQuantity = it },
                label = { Text("Quantity") },
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = productPrice,
                onValueChange = { productPrice = it },
                label = { Text("Price") },
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(20.dp))

            // Gradient Add Button
            Button(
                onClick = {
                    productViewModel.uploadProduct(
                        name = productName,
                        quantity = productQuantity,
                        price = productPrice
                    )

                    productName = ""
                    productQuantity = ""
                    productPrice = ""
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xFF6A11CB), Color(0xFF2575FC))
                            ),
                            shape = RoundedCornerShape(15.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Add Product", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddProductPreview() {
    AddProductScreen(rememberNavController())
}
