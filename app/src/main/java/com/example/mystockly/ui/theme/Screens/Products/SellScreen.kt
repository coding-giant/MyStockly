package com.example.mystockly.ui.theme.Screens.Products

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.mystockly.Data.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SellProductScreen(navController: NavHostController, productId: String) {
    val context = LocalContext.current
    val viewModel = ProductViewModel(navController, context)

    var quantityToSell by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Move Product") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = quantityToSell,
                onValueChange = { quantityToSell = it },
                label = { Text("Quantity to Move") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val qty = quantityToSell.toIntOrNull() ?: 0
                    if (qty > 0) {
                        viewModel.sellProduct(productId, qty)
                        navController.popBackStack() // return to list
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Move to Shop")
            }
        }
    }
}
