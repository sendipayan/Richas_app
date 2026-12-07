package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.model.Product
import com.example.ui.components.ProductDetailBottomBar
import com.example.ui.components.ProductDetailsMobileLayout
import com.example.ui.components.ProductDetailsTabletLayout

@Composable
fun ProductDetailScreen(
    product: Product,
    isFavorite: Boolean,
    preferredSize: String,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onAddToCart: (String) -> Unit,
    modifier: Modifier = Modifier,
    isExpandedWidth: Boolean
) {
    BackHandler(onBack = onBack)

    var selectedSize by remember(product.id) {
        mutableStateOf(
            if (preferredSize in product.sizes) preferredSize else product.sizes.first()
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.surface,
        bottomBar = {
            if (!isExpandedWidth)
                ProductDetailBottomBar(
                    product,
                    onAddToCart,
                    selectedSize,
                    false
                )
        }
    ) { innerPadding ->
        Box (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
           if (isExpandedWidth){
               ProductDetailsTabletLayout(
                   product,
                   onBack,
                   isFavorite,
                   onToggleFavorite,
                   selectedSize,
                   { selectedSize = it },
                   onAddToCart,
                   true
               )
           } else {
               ProductDetailsMobileLayout(
                   product,
                   onBack,
                   isFavorite,
                   onToggleFavorite,
                   selectedSize
               ) {
                   selectedSize = it
               }
           }
        }
    }
}

