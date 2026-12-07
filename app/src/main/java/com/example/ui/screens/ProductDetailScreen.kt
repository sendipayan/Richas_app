package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.model.Product
import com.example.ui.components.ProductDetailBottomBar
import com.example.ui.components.ProductDetailsMobileLayout
import com.example.ui.components.ProductDetailsTabletLayout
import com.example.ui.components.ProductPhoto
import com.example.ui.components.formatPrice
import com.example.ui.theme.MonoSmallStyle
import com.example.ui.theme.RichasTheme
import java.util.Locale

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
                    isExpandedWidth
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
                   isExpandedWidth
               )
           } else {
               ProductDetailsMobileLayout(
                   product,
                   onBack,
                   isFavorite,
                   onToggleFavorite,
                   selectedSize,
                   { selectedSize = it }
               )
           }
        }
    }
}

