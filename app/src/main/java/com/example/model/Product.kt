package com.example.model

import androidx.annotation.DrawableRes

enum class ProductCategory(val label: String) {
    ALL("All"),
    KNITWEAR("Knitwear"),
    OUTERWEAR("Outerwear"),
    BAGS("Bags"),
    SILK("Silk"),
}

enum class SortOption(val label: String) {
    FEATURED("Featured"),
    PRICE_LOW_HIGH("Price: Low to High"),
    PRICE_HIGH_LOW("Price: High to Low"),
    TOP_RATED("Top Rated"),
}

sealed interface ProductImage {
    data class RemoteUrl(
        val url: String,
        @DrawableRes val fallbackRes: Int,
    ) : ProductImage

    data class LocalDrawable(
        @DrawableRes val resId: Int,
    ) : ProductImage
}

data class Product(
    val id: String,
    val name: String,
    val subtitle: String,
    val category: ProductCategory,
    val price: Double,
    val originalPrice: Double? = null,
    val rating: Double,
    val reviewCount: Int,
    val description: String,
    val fabricAndCare: String,
    val sizes: List<String>,
    val colorName: String,
    val image: ProductImage,
    val isAutumnEdit: Boolean = false,
    val isRecommended: Boolean = true,
)

data class CartItem(
    val product: Product,
    val selectedSize: String,
    val quantity: Int = 1,
) {
    val lineTotal: Double get() = product.price * quantity
}

data class OrderRecord(
    val orderNumber: String,
    val dateLabel: String,
    val itemCount: Int,
    val totalAmount: Double,
    val status: String,
)

data class NotificationItem(
    val id: String,
    val title: String,
    val body: String,
    val timestamp: String,
    val isUnread: Boolean,
)
