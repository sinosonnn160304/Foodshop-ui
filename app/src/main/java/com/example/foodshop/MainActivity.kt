package com.example.foodshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.foodshop.ui.FoodShopNavigation
import com.example.foodshop.ui.theme.FoodShopTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodShopTheme {
                FoodShopNavigation()
            }
        }
    }
}