package com.example.mystockly.ui.theme.Screens.Products

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.mystockly.Data.ProductViewModel
import com.example.mystockly.Models.productData
import com.example.mystockly.Navigation.ROUTE_LISTPRODUCT

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateProductScreen(
    navController: NavHostController,
    productId: String
) {
    val context = LocalContext.current
    val productViewModel = ProductViewModel(navController, context)

    // States for product data
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    // Fetch product from Firebase
    LaunchedEffect(productId) {
        productViewModel.databaseReference.child(productId).get().addOnSuccessListener { snapshot ->
            val product = snapshot.getValue(productData::class.java)
            product?.let {
                name = it.name
                quantity = it.quantity
                price = it.price
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Update Product", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF4CAF50))
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- Dropdown for product name ---
            var expanded by remember { mutableStateOf(false) }
            val productOptions = listOf("HR", "COSCO", "KOT", "Pipes", "SunBurner")

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { }, // Prevent manual typing
                    readOnly = true,
                    label = { Text("Product Name") },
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
                                name = option
                                expanded = false
                            }
                        )
                    }
                }
            }




            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = quantity,
                onValueChange = { quantity = it },
                label = { Text("Quantity") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Price") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    // Fetch current product first
                    productViewModel.databaseReference.child(productId).get()
                        .addOnSuccessListener { snapshot ->
                            val existingProduct = snapshot.getValue(productData::class.java)
                            if (existingProduct != null) {
                                val currentQty = existingProduct.quantity.toIntOrNull() ?: 0
                                val addedQty = quantity.toIntOrNull() ?: 0
                                val newQty = currentQty + addedQty

                                val updatedProduct = existingProduct.copy(
                                    name = name,
                                    quantity = newQty.toString(),
                                    price = price // you can also decide to keep old price
                                )

                                productViewModel.databaseReference
                                    .child(productId)
                                    .setValue(updatedProduct)
                                    .addOnSuccessListener {
                                        navController.navigate(ROUTE_LISTPRODUCT) {
                                            popUpTo(ROUTE_LISTPRODUCT) { inclusive = true }
                                        }
                                    }
                            }
                        }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Update Product")
            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun UpdateProductPreview() {
    UpdateProductScreen(rememberNavController(), productId = "sampleId")
}
