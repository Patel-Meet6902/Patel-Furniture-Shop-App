package com.example.patel_furniture_shop.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import com.example.patel_furniture_shop.data.FurnitureItem
import com.example.patel_furniture_shop.ui.screens.CartScreen
import com.example.patel_furniture_shop.ui.screens.HomeScreen

@Composable
fun FurnitureShopApp() {
    var currentScreen by remember { mutableStateOf("home") }
    var cartItems by remember { mutableStateOf(listOf<FurnitureItem>()) }

    MaterialTheme {
        Surface(color = Color(0xFFF8F3EF)) {
            when (currentScreen) {
                "home" -> HomeScreen(
                    cartItems = cartItems,
                    onAddToCart = { item ->
                        cartItems = cartItems + item
                    },
                    onCartClick = {
                        currentScreen = "cart"
                    }
                )

                "cart" -> CartScreen(
                    cartItems = cartItems,
                    onBackClick = {
                        currentScreen = "home"
                    },
                    onAddItem = { item ->
                        cartItems = cartItems + item
                    },
                    onRemoveItem = { item ->
                        cartItems = cartItems - item
                    },
                    onClearCart = {
                        cartItems = emptyList()
                    }
                )
            }
        }
    }
}