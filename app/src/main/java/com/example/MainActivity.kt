package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.ProductCategory
import com.example.model.SortOption
import com.example.ui.RichasViewModel
import com.example.ui.components.FilterSortBottomSheet
import com.example.ui.components.NotificationsBottomSheet
import com.example.ui.components.ROUTE_CART
import com.example.ui.components.ROUTE_HOME
import com.example.ui.components.ROUTE_PRODUCT_DETAIL
import com.example.ui.components.ROUTE_PROFILE
import com.example.ui.components.ROUTE_SHOP
import com.example.ui.components.RichasBottomNavigationBar
import com.example.ui.screens.CartScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProductDetailScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ShopScreen
import com.example.ui.theme.RichasTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: RichasViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val darkTheme = uiState.darkThemeOverride ?: isSystemInDarkTheme()

            RichasApp(
                viewModel = viewModel,
                darkTheme = darkTheme,
            )
        }
    }
}

@Composable
fun RichasApp(
    viewModel: RichasViewModel,
    darkTheme: Boolean = isSystemInDarkTheme(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestinationRoute = navBackStackEntry?.destination?.route ?: ROUTE_HOME
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    var showNotifications by remember { mutableStateOf(false) }
    var showFilterSheet by remember { mutableStateOf(false) }

    val isTopLevelRoute = currentDestinationRoute in setOf(
        ROUTE_HOME,
        ROUTE_SHOP,
        ROUTE_CART,
        ROUTE_PROFILE,
    )

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openProductDetail(productId: String) {
        navController.navigate("$ROUTE_PRODUCT_DETAIL/$productId")
    }

    if (showNotifications) {
        NotificationsBottomSheet(
            notifications = uiState.notifications,
            onMarkAllRead = { viewModel.markAllNotificationsRead() },
            onDismiss = { showNotifications = false },
        )
    }

    if (showFilterSheet) {
        FilterSortBottomSheet(
            sortOption = uiState.sortOption,
            autumnEditOnly = uiState.autumnEditOnly,
            onSelectSort = { viewModel.setSortOption(it) },
            onToggleAutumnEdit = { viewModel.setAutumnEditOnly(it) },
            onReset = {
                viewModel.setSortOption(SortOption.FEATURED)
                viewModel.setAutumnEditOnly(false)
                viewModel.selectCategory(ProductCategory.ALL)
                viewModel.updateSearchQuery("")
            },
            onDismiss = { showFilterSheet = false },
        )
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val constraints = this
        val isExpandedWidth = constraints.maxWidth >= 600.dp

        RichasTheme(
            darkTheme = darkTheme,
            isExpandedWidth = isExpandedWidth,
        ) {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.surface,
                contentWindowInsets = if (isTopLevelRoute) {
                    WindowInsets.safeDrawing
                } else {
                    WindowInsets(0, 0, 0, 0)
                },
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (isTopLevelRoute && !isExpandedWidth) {
                        RichasBottomNavigationBar(
                            currentRoute = currentDestinationRoute,
                            cartCount = uiState.totalCartCount,
                            onNavigate = ::navigateTopLevel,
                        )
                    }
                },
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    if (isTopLevelRoute && isExpandedWidth) {
                        RichasNavigationRail(
                            currentRoute = currentDestinationRoute,
                            cartCount = uiState.totalCartCount,
                            onNavigate = ::navigateTopLevel,
                        )
                        VerticalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    }

                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_HOME,
                        modifier = Modifier.weight(1f),
                    ) {
                        composable(ROUTE_HOME) {
                            HomeScreen(
                                uiState = uiState,
                                isExpandedWidth = isExpandedWidth,
                                onNotificationsClick = { showNotifications = true },
                                onSearchQueryChange = viewModel::updateSearchQuery,
                                onFilterClick = { showFilterSheet = true },
                                onBannerClick = {
                                    viewModel.setAutumnEditOnly(true)
                                    viewModel.selectCategory(ProductCategory.ALL)
                                    navigateTopLevel(ROUTE_SHOP)
                                },
                                onSeeAllCategoriesClick = {
                                    viewModel.setAutumnEditOnly(false)
                                    navigateTopLevel(ROUTE_SHOP)
                                },
                                onCategorySelected = viewModel::selectCategory,
                                onToggleGridView = viewModel::toggleGridView,
                                onProductClick = { openProductDetail(it.id) },
                                onFavoriteClick = { product ->
                                    viewModel.toggleFavorite(product.id)
                                },
                                onClearFilters = {
                                    viewModel.selectCategory(ProductCategory.ALL)
                                    viewModel.updateSearchQuery("")
                                    viewModel.setAutumnEditOnly(false)
                                    viewModel.setSortOption(SortOption.FEATURED)
                                },
                            )
                        }

                        composable(ROUTE_SHOP) {
                            ShopScreen(
                                uiState = uiState,
                                isExpandedWidth = isExpandedWidth,
                                onSearchQueryChange = viewModel::updateSearchQuery,
                                onFilterClick = { showFilterSheet = true },
                                onCategorySelected = viewModel::selectCategory,
                                onToggleAutumnEdit = {
                                    viewModel.setAutumnEditOnly(!uiState.autumnEditOnly)
                                },
                                onProductClick = { openProductDetail(it.id) },
                                onFavoriteClick = { viewModel.toggleFavorite(it.id) },
                                onClearFilters = {
                                    viewModel.selectCategory(ProductCategory.ALL)
                                    viewModel.updateSearchQuery("")
                                    viewModel.setAutumnEditOnly(false)
                                    viewModel.setSortOption(SortOption.FEATURED)
                                },
                            )
                        }

                        composable(ROUTE_CART) {
                            CartScreen(
                                uiState = uiState,
                                isExpandedWidth = isExpandedWidth,
                                onProductClick = { openProductDetail(it.id) },
                                onUpdateQuantity = viewModel::updateCartQuantity,
                                onRemoveItem = viewModel::removeFromCart,
                                onApplyPromoCode = { code ->
                                    val applied = viewModel.applyPromoCode(code)
                                    if (applied) {
                                        coroutineScope.launch {
                                            snackbarHostState.showSnackbar("Autumn Edit 25% discount applied")
                                        }
                                    }
                                    applied
                                },
                                onClearPromoCode = viewModel::clearPromoCode,
                                onPlaceOrder = viewModel::placeOrder,
                                onBrowseShop = { navigateTopLevel(ROUTE_SHOP) },
                            )
                        }

                        composable(ROUTE_PROFILE) {
                            ProfileScreen(
                                uiState = uiState,
                                isExpandedWidth = isExpandedWidth,
                                onProductClick = { openProductDetail(it.id) },
                                onFavoriteClick = { viewModel.toggleFavorite(it.id) },
                                onToggleDarkTheme = { isDark -> viewModel.setDarkThemeOverride(isDark) },
                                onSelectPreferredSize = viewModel::setPreferredSize,
                            )
                        }

                        composable(
                            route = "$ROUTE_PRODUCT_DETAIL/{productId}",
                            arguments = listOf(navArgument("productId") { type = NavType.StringType }),
                        ) { backStackEntry ->
                            val productId = backStackEntry.arguments?.getString("productId")
                            val product = productId?.let(viewModel::findProduct)
                            if (product != null) {
                                ProductDetailScreen(
                                    product = product,
                                    isExpandedWidth = isExpandedWidth,
                                    isFavorite = product.id in uiState.favoriteIds,
                                    preferredSize = uiState.preferredSize,
                                    onBack = { navController.popBackStack() },
                                    onToggleFavorite = { viewModel.toggleFavorite(product.id) },
                                    onAddToCart = { size ->
                                        viewModel.addToCart(product, size)
                                        coroutineScope.launch {
                                            snackbarHostState.showSnackbar("${product.name} ($size) added to bag")
                                        }
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RichasNavigationRail(
    currentRoute: String,
    cartCount: Int,
    onNavigate: (String) -> Unit,
) {
    val railColors = NavigationRailItemDefaults.colors(
        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
        selectedTextColor = MaterialTheme.colorScheme.primary,
        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
    )

    NavigationRail(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier.fillMaxHeight(),
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        NavigationRailItem(
            selected = currentRoute == ROUTE_HOME,
            onClick = { onNavigate(ROUTE_HOME) },
            icon = {
                Icon(
                    imageVector = if (currentRoute == ROUTE_HOME) Icons.Filled.Home else Icons.Outlined.Home,
                    contentDescription = "Home",
                )
            },
            label = { Text("Home") },
            colors = railColors,
        )
        NavigationRailItem(
            selected = currentRoute == ROUTE_SHOP,
            onClick = { onNavigate(ROUTE_SHOP) },
            icon = {
                Icon(
                    imageVector = if (currentRoute == ROUTE_SHOP) Icons.Filled.GridView else Icons.Outlined.GridView,
                    contentDescription = "Shop",
                )
            },
            label = { Text("Shop") },
            colors = railColors,
        )
        NavigationRailItem(
            selected = currentRoute == ROUTE_CART,
            onClick = { onNavigate(ROUTE_CART) },
            icon = {
                BadgedBox(
                    badge = {
                        if (cartCount > 0) {
                            Badge(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                            ) {
                                Text(cartCount.toString())
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (currentRoute == ROUTE_CART) Icons.Filled.ShoppingBag else Icons.Outlined.ShoppingBag,
                        contentDescription = "Cart",
                    )
                }
            },
            label = { Text("Cart") },
            colors = railColors,
        )
        NavigationRailItem(
            selected = currentRoute == ROUTE_PROFILE,
            onClick = { onNavigate(ROUTE_PROFILE) },
            icon = {
                Icon(
                    imageVector = if (currentRoute == ROUTE_PROFILE) Icons.Filled.Person else Icons.Outlined.Person,
                    contentDescription = "Profile",
                )
            },
            label = { Text("Profile") },
            colors = railColors,
        )
    }
}
