package com.example.patel_furniture_shop.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.patel_furniture_shop.data.FurnitureItem
import com.example.patel_furniture_shop.ui.components.CartItemCard

@Composable
fun CartScreen(
    cartItems: List<FurnitureItem>,
    onBackClick: () -> Unit,
    onAddItem: (FurnitureItem) -> Unit,
    onRemoveItem: (FurnitureItem) -> Unit,
    onClearCart: () -> Unit
) {
    var showOrderDialog by remember { mutableStateOf(false) }

    val groupedItems = cartItems.groupBy { it.id }
    val totalPrice = cartItems.sumOf { it.price }
    val deliveryFee = if (cartItems.isEmpty()) 0.0 else 25.00
    val finalTotal = totalPrice + deliveryFee

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextButton(onClick = onBackClick) {
            Text(text = "← Back to Shop", color = Color(0xFF5D4037))
        }

        Text(
            text = "Shopping Bag",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3E2723)
        )

        Text(
            text = "Review your selected furniture before placing the order.",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (cartItems.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Your shopping bag is empty.",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF3E2723)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Go back to the shop and add furniture items.",
                        color = Color.Gray
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(groupedItems.values.toList()) { sameItems ->
                    val item = sameItems.first()
                    val quantity = sameItems.size

                    CartItemCard(
                        item = item,
                        quantity = quantity,
                        onAddMore = {
                            onAddItem(item)
                        },
                        onRemoveOne = {
                            onRemoveItem(item)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OrderSummaryCard(
                itemTotal = totalPrice,
                deliveryFee = deliveryFee,
                finalTotal = finalTotal,
                onClearCart = onClearCart,
                onPlaceOrder = {
                    showOrderDialog = true
                }
            )
        }
    }

    if (showOrderDialog) {
        AlertDialog(
            onDismissRequest = { showOrderDialog = false },
            title = {
                Text(text = "Order Placed")
            },
            text = {
                Text(
                    text = "Thank you for shopping with Patel Furniture Shop. Your order total is $${String.format("%.2f", finalTotal)}."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showOrderDialog = false
                        onClearCart()
                    }
                ) {
                    Text(text = "OK")
                }
            }
        )
    }
}

@Composable
fun OrderSummaryCard(
    itemTotal: Double,
    deliveryFee: Double,
    finalTotal: Double,
    onClearCart: () -> Unit,
    onPlaceOrder: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF3E2723)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "Order Summary",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(10.dp))

            SummaryRow("Items Total", itemTotal)
            SummaryRow("Delivery Fee", deliveryFee)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Final Total: $${String.format("%.2f", finalTotal)}",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFFCC80)
            )

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onPlaceOrder,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCC80))
            ) {
                Text(
                    text = "Place Order",
                    color = Color(0xFF3E2723),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onClearCart,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8D6E63))
            ) {
                Text(text = "Clear Bag")
            }
        }
    }
}

@Composable
fun SummaryRow(label: String, amount: Double) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = Color(0xFFD7CCC8))
        Text(
            text = "$${String.format("%.2f", amount)}",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}