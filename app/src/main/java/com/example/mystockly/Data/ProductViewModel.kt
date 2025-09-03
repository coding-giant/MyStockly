package com.example.mystockly.Data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation.NavHostController
import com.example.mystockly.Models.productData
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class ProductViewModel(var navController: NavHostController, var context: Context) {

    val databaseReference: DatabaseReference =
        FirebaseDatabase.getInstance().getReference("Products")

    // CREATE (Upload Product)
    fun uploadProduct(name: String, price: String, quantity: String) {
        val productId = System.currentTimeMillis().toString()
        val productRef = databaseReference.child(productId)

        val currentUser = FirebaseAuth.getInstance().currentUser
        val userId = currentUser?.uid ?: ""

        val productData = productData(
            id = productId,
            name = name,
            quantity = quantity,
            price = price,
            userId = userId,
        )

        productRef.setValue(productData).addOnCompleteListener {
            if (it.isSuccessful) {
                Toast.makeText(context, "Product added successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    context,
                    "Error: ${it.exception?.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // READ (Fetch all products)
    fun allProducts(
        product: MutableState<productData>,
        products: SnapshotStateList<productData>
    ): SnapshotStateList<productData> {
        databaseReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                products.clear()
                for (snap in snapshot.children) {
                    val retrievedProduct = snap.getValue(productData::class.java)
                    if (retrievedProduct != null) {
                        val withId = retrievedProduct.copy(id = snap.key ?: "")
                        product.value = withId
                        products.add(withId)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(
                    context,
                    "Database error: ${error.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })

        return products
    }

    // DELETE
    fun deleteProduct(productId: String) {
        databaseReference.child(productId).removeValue()
            .addOnSuccessListener {
                Toast.makeText(context, "Product deleted", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to delete", Toast.LENGTH_SHORT).show()
            }
    }
    // SELL
    fun sellProduct(productId: String, sellQuantity: Int) {
        val productRef = databaseReference.child(productId)

        productRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val product = snapshot.getValue(productData::class.java)
                if (product != null) {
                    val currentQuantity = product.quantity.toIntOrNull() ?: 0
                    if (sellQuantity <= 0) {
                        Toast.makeText(context, "Invalid quantity", Toast.LENGTH_SHORT).show()
                        return
                    }
                    if (currentQuantity >= sellQuantity) {
                        val newQuantity = currentQuantity - sellQuantity
                        val updatedProduct = product.copy(quantity = newQuantity.toString())
                        productRef.setValue(updatedProduct)
                            .addOnSuccessListener {
                                Toast.makeText(context, "Product moved to shop!", Toast.LENGTH_SHORT).show()
                                recordSale(productId, product.name, sellQuantity, product.price)

                            }
                            .addOnFailureListener {
                                Toast.makeText(context, "Failed to update", Toast.LENGTH_SHORT).show()
                            }
                    } else {
                        Toast.makeText(context, "Not enough stock!", Toast.LENGTH_SHORT).show()
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }


    // RECORD SALE
    fun recordSale(productId: String, productName: String, qty: Int, price: String) {
        val salesRef = FirebaseDatabase.getInstance().getReference("Sales")
        val saleId = System.currentTimeMillis().toString()

        val currentUser = FirebaseAuth.getInstance().currentUser
        val userId = currentUser?.uid ?: ""

        val sale = mapOf(
            "id" to saleId,
            "productId" to productId,
            "productName" to productName,
            "quantity" to qty.toString(),
            "price" to price, // Save price here
            "date" to java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.getDefault()).format(java.util.Date()),
            "userId" to userId
        )

        salesRef.child(saleId).setValue(sale)
    }


    // UPDATE
    // UPDATE (Adjust stock: add or subtract)
    fun updateProduct(
        productId: String,
        name: String,
        quantity: String,
        price: String
    ) {
        val productRef = databaseReference.child(productId)

        productRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val product = snapshot.getValue(productData::class.java)
                if (product != null) {
                    val currentQuantity = product.quantity.toIntOrNull() ?: 0
                    val changeQuantity = quantity.toIntOrNull() ?: 0
                    var newQuantity = currentQuantity + changeQuantity

                    if (newQuantity < 0) {
                        newQuantity = 0 // prevent negative stock
                        Toast.makeText(context, "Stock cannot go below zero, adjusted to 0", Toast.LENGTH_SHORT).show()
                    }

                    val currentUser = FirebaseAuth.getInstance().currentUser
                    val userId = currentUser?.uid ?: ""

                    val updatedProduct = productData(
                        id = productId,
                        name = name,
                        quantity = newQuantity.toString(),
                        price = price,
                        userId = userId
                    )

                    productRef.setValue(updatedProduct)
                        .addOnSuccessListener {
                            Toast.makeText(context, "Product stock updated", Toast.LENGTH_SHORT).show()
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Update failed", Toast.LENGTH_SHORT).show()
                        }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

}
