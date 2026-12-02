package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.RichasCatalog
import com.example.model.CartItem
import com.example.model.NotificationItem
import com.example.model.OrderRecord
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.SortOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class RichasUiState(
    val allProducts: List<Product> = RichasCatalog.products,
    val selectedCategory: ProductCategory = ProductCategory.ALL,
    val searchQuery: String = "",
    val sortOption: SortOption = SortOption.FEATURED,
    val autumnEditOnly: Boolean = false,
    val isGridView: Boolean = true,
    val favoriteIds: Set<String> = RichasCatalog.initialFavorites,
    val cartItems: List<CartItem> = RichasCatalog.initialCart,
    val appliedPromoCode: String? = null,
    val notifications: List<NotificationItem> = RichasCatalog.initialNotifications,
    val orders: List<OrderRecord> = RichasCatalog.initialOrders,
    val darkThemeOverride: Boolean? = null,
    val preferredSize: String = "M",
) {
    val totalCartCount: Int
        get() = cartItems.sumOf { it.quantity }

    val unreadNotificationCount: Int
        get() = notifications.count { it.isUnread }

    val homeRecommendedProducts: List<Product>
        get() {
            val base = allProducts.filter { product ->
                val matchesCategory = selectedCategory == ProductCategory.ALL ||
                    product.category == selectedCategory
                val matchesQuery = searchQuery.isBlank() ||
                    product.name.contains(searchQuery, ignoreCase = true) ||
                    product.subtitle.contains(searchQuery, ignoreCase = true) ||
                    product.category.label.contains(searchQuery, ignoreCase = true)
                val matchesAutumn = !autumnEditOnly || product.isAutumnEdit
                val showInHome = if (selectedCategory == ProductCategory.ALL &&
                    searchQuery.isBlank() &&
                    !autumnEditOnly
                ) {
                    product.isRecommended
                } else {
                    true
                }
                matchesCategory && matchesQuery && matchesAutumn && showInHome
            }
            return sortProducts(base)
        }

    val shopCatalogProducts: List<Product>
        get() {
            val filtered = allProducts.filter { product ->
                val matchesCategory = selectedCategory == ProductCategory.ALL ||
                    product.category == selectedCategory
                val matchesQuery = searchQuery.isBlank() ||
                    product.name.contains(searchQuery, ignoreCase = true) ||
                    product.subtitle.contains(searchQuery, ignoreCase = true) ||
                    product.description.contains(searchQuery, ignoreCase = true)
                val matchesAutumn = !autumnEditOnly || product.isAutumnEdit
                matchesCategory && matchesQuery && matchesAutumn
            }
            return sortProducts(filtered)
        }

    val favoriteProducts: List<Product>
        get() = allProducts.filter { it.id in favoriteIds }

    val cartSubtotal: Double
        get() = cartItems.sumOf { it.lineTotal }

    val promoDiscountAmount: Double
        get() = if (appliedPromoCode.equals("AUTUMN25", ignoreCase = true)) {
            cartSubtotal * 0.25
        } else {
            0.0
        }

    val cartTotal: Double
        get() = (cartSubtotal - promoDiscountAmount).coerceAtLeast(0.0)

    private fun sortProducts(items: List<Product>): List<Product> = when (sortOption) {
        SortOption.FEATURED -> items
        SortOption.PRICE_LOW_HIGH -> items.sortedBy { it.price }
        SortOption.PRICE_HIGH_LOW -> items.sortedByDescending { it.price }
        SortOption.TOP_RATED -> items.sortedByDescending { it.rating }
    }
}

class RichasViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(RichasUiState())
    val uiState: StateFlow<RichasUiState> = _uiState.asStateFlow()

    fun selectCategory(category: ProductCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setSortOption(option: SortOption) {
        _uiState.update { it.copy(sortOption = option) }
    }

    fun setAutumnEditOnly(enabled: Boolean) {
        _uiState.update { it.copy(autumnEditOnly = enabled) }
    }

    fun toggleGridView() {
        _uiState.update { it.copy(isGridView = !it.isGridView) }
    }

    fun toggleFavorite(productId: String) {
        _uiState.update { state ->
            val updated = if (productId in state.favoriteIds) {
                state.favoriteIds - productId
            } else {
                state.favoriteIds + productId
            }
            state.copy(favoriteIds = updated)
        }
    }

    fun addToCart(product: Product, size: String) {
        _uiState.update { state ->
            val existingIndex = state.cartItems.indexOfFirst {
                it.product.id == product.id && it.selectedSize == size
            }
            val updatedCart = if (existingIndex >= 0) {
                state.cartItems.mapIndexed { index, item ->
                    if (index == existingIndex) item.copy(quantity = item.quantity + 1) else item
                }
            } else {
                state.cartItems + CartItem(product = product, selectedSize = size, quantity = 1)
            }
            state.copy(cartItems = updatedCart)
        }
    }

    fun updateCartQuantity(productId: String, size: String, delta: Int) {
        _uiState.update { state ->
            val updatedCart = state.cartItems.mapNotNull { item ->
                if (item.product.id == productId && item.selectedSize == size) {
                    val newQty = item.quantity + delta
                    if (newQty <= 0) null else item.copy(quantity = newQty)
                } else {
                    item
                }
            }
            state.copy(cartItems = updatedCart)
        }
    }

    fun removeFromCart(productId: String, size: String) {
        _uiState.update { state ->
            state.copy(
                cartItems = state.cartItems.filterNot {
                    it.product.id == productId && it.selectedSize == size
                }
            )
        }
    }

    fun applyPromoCode(code: String): Boolean {
        val normalized = code.trim().uppercase(Locale.US)
        return if (normalized == "AUTUMN25") {
            _uiState.update { it.copy(appliedPromoCode = normalized) }
            true
        } else {
            false
        }
    }

    fun clearPromoCode() {
        _uiState.update { it.copy(appliedPromoCode = null) }
    }

    fun placeOrder(): OrderRecord? {
        val current = _uiState.value
        if (current.cartItems.isEmpty()) return null
        val dateStr = SimpleDateFormat("MMM d, yyyy", Locale.US).format(Date())
        val order = OrderRecord(
            orderNumber = "RCH-${(5000..9999).random()}",
            dateLabel = dateStr,
            itemCount = current.totalCartCount,
            totalAmount = current.cartTotal,
            status = "Confirmed",
        )
        _uiState.update { state ->
            state.copy(
                cartItems = emptyList(),
                appliedPromoCode = null,
                orders = listOf(order) + state.orders,
            )
        }
        return order
    }

    fun markAllNotificationsRead() {
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map { it.copy(isUnread = false) }
            )
        }
    }

    fun setDarkThemeOverride(dark: Boolean?) {
        _uiState.update { it.copy(darkThemeOverride = dark) }
    }

    fun setPreferredSize(size: String) {
        _uiState.update { it.copy(preferredSize = size) }
    }

    fun findProduct(productId: String): Product? =
        _uiState.value.allProducts.firstOrNull { it.id == productId }
}
