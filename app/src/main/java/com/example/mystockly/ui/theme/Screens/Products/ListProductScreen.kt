package com.example.mystockly.ui.theme.Screens.Products



import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.mystockly.Data.ProductViewModel
import com.example.mystockly.Models.productData
import com.example.mystockly.Navigation.ROUTE_SELLPRODUCT
import com.example.mystockly.Navigation.ROUTE_UPDATEPRODUCT

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel = ProductViewModel(navController, context)


    val product = remember { mutableStateOf(productData("","","","","")) }
    val products = remember { mutableStateListOf<productData>() }

    // Fetch products from Firebase
   LaunchedEffect(Unit) {
        viewModel.allProducts(product, products)
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Product List") })

        }

    ) { paddingValues ->
        LazyColumn(contentPadding = paddingValues) {
            items(products) { productItem ->
                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Name: ${productItem.name}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(text = "Price: ${productItem.price}")
                        Text(text = "Quantity: ${productItem.quantity}")
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Delete Button
                            Text(
                                text = "Delete",
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier
                                    .padding(8.dp)
                                    .clickable {
                                        viewModel.deleteProduct(productItem.id)
                                    }
                            )

                            // Sell Button
                            Text(
                                text = "Move to Shop",
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier
                                    .padding(8.dp)
                                    .clickable {
                                        navController.navigate("$ROUTE_SELLPRODUCT/${productItem.id}")
                                    }
                            )

                            // Update Button
                            Text(
                                text = "Update",
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .padding(8.dp)
                                    .clickable {
                                        navController.navigate("$ROUTE_UPDATEPRODUCT/${productItem.id}")
                                    }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun ProductListPreview() {
    ProductListScreen(rememberNavController())
}
