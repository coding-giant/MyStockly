package com.example.mystockly.ui.theme.Screens.Products

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.mystockly.Models.SaleData
import com.google.firebase.database.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(navController: NavHostController) {
    val sales = remember { mutableStateListOf<SaleData>() }

    LaunchedEffect(Unit) {
        val salesRef = FirebaseDatabase.getInstance().getReference("Sales")
        salesRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                sales.clear()
                for (snap in snapshot.children) {
                    val sale = snap.getValue(SaleData::class.java)
                    if (sale != null) {
                        sales.add(sale)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }
    //total sales to shop


    // --- Calculate Summary ---
    val totalItems = sales.sumOf { it.quantity.toIntOrNull() ?: 0 }
    val totalRevenue = sales.sumOf {
        (it.quantity.toIntOrNull() ?: 0) * (it.price.toIntOrNull() ?: 0)
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Sales Report") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            // --- Summary Section ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Summary", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Total Items Sold: $totalItems")
                    Text("Total Revenue: Ksh${totalRevenue}")
                }
            }

            // --- Sales List ---
            LazyColumn {
                items(sales) { sale ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Product: ${sale.productName}")
                            Text("Quantity: ${sale.quantity}")
                            Text("Price: Ksh${sale.price}")
                            Text("Revenue: Ksh${(sale.quantity.toIntOrNull() ?: 0) * (sale.price.toIntOrNull() ?: 0)}")
                            Text("Date: ${sale.date}")
                        }
                    }
                }
            }
        }
    }
}
