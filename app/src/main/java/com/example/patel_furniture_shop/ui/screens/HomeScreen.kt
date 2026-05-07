package com.example.patel_furniture_shop.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.patel_furniture_shop.data.FurnitureData
import com.example.patel_furniture_shop.data.FurnitureItem
import com.example.patel_furniture_shop.ui.components.AppTopBar
import com.example.patel_furniture_shop.ui.components.FurnitureCard
import com.example.patel_furniture_shop.ui.components.SearchBox

@Composable
fun HomeScreen(
    cartItems: List<FurnitureItem>,
    onAddToCart: (FurnitureItem) -> Unit,
    onCartClick: () -> Unit
) {
    var searchText by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val categories = listOf("All", "Living Room", "Bedroom", "Dining", "Office", "Storage")

    val filteredItems = FurnitureData.furnitureItems.filter { item ->
        val matchesSearch =
            item.name.contains(searchText, ignoreCase = true) ||
                    item.description.contains(searchText, ignoreCase = true) ||
                    item.category.contains(searchText, ignoreCase = true)

        val matchesCategory =
            selectedCategory == "All" || item.category == selectedCategory

        matchesSearch && matchesCategory
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        AppTopBar(
            cartCount = cartItems.size,
            onCartClick = onCartClick
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Furniture Collection",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3E2723)
        )

        Text(
            text = "Choose furniture and add it to your shopping bag.",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(12.dp))

        SearchBox(
            searchText = searchText,
            onSearchChange = { searchText = it }
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    categories.take(3).forEach { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            label = { Text(category) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    categories.drop(3).forEach { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            label = { Text(category) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }

            if (filteredItems.isEmpty()) {
                item {
                    Text(
                        text = "No furniture found. Try another search.",
                        fontSize = 16.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 20.dp)
                    )
                }
            } else {
                items(filteredItems) { item ->
                    FurnitureCard(
                        item = item,
                        onAddClick = {
                            onAddToCart(item)
                        }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}