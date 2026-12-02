package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.SortOption
import com.example.ui.RichasUiState
import com.example.ui.components.AutumnEditBanner
import com.example.ui.components.CategoryChipRow
import com.example.ui.components.ProductGridCard
import com.example.ui.components.ProductListCard
import com.example.ui.components.RichasSearchBar
import com.example.ui.components.RichasTopAppBar

@Composable
fun HomeScreen(
    uiState: RichasUiState,
    isExpandedWidth: Boolean,
    onNotificationsClick: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onFilterClick: () -> Unit,
    onBannerClick: () -> Unit,
    onSeeAllCategoriesClick: () -> Unit,
    onCategorySelected: (ProductCategory) -> Unit,
    onToggleGridView: () -> Unit,
    onProductClick: (Product) -> Unit,
    onFavoriteClick: (Product) -> Unit,
    onClearFilters: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val products = uiState.homeRecommendedProducts
    val columnCount = when {
        !uiState.isGridView -> 1
        isExpandedWidth -> 3
        else -> 2
    }
    val hasActiveFilter = uiState.autumnEditOnly || uiState.sortOption != SortOption.FEATURED

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(columnCount),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 900.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(span = { GridItemSpan(columnCount) }) {
                RichasTopAppBar(
                    unreadCount = uiState.unreadNotificationCount,
                    onNotificationsClick = onNotificationsClick,
                )
            }

            item(span = { GridItemSpan(columnCount) }) {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    RichasSearchBar(
                        query = uiState.searchQuery,
                        onQueryChange = onSearchQueryChange,
                        onFilterClick = onFilterClick,
                        hasActiveFilter = hasActiveFilter,
                    )
                }
            }

            item(span = { GridItemSpan(columnCount) }) {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .padding(top = 12.dp),
                ) {
                    AutumnEditBanner(onClick = onBannerClick)
                }
            }

            item(span = { GridItemSpan(columnCount) }) {
                Column(
                    modifier = Modifier.padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.categories_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = stringResource(R.string.see_all),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clickable(onClick = onSeeAllCategoriesClick)
                                .padding(horizontal = 4.dp, vertical = 8.dp)
                                .testTag("see_all_categories"),
                        )
                    }
                    CategoryChipRow(
                        selectedCategory = uiState.selectedCategory,
                        onCategorySelected = onCategorySelected,
                    )
                }
            }

            item(span = { GridItemSpan(columnCount) }) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (uiState.selectedCategory == ProductCategory.ALL &&
                            uiState.searchQuery.isBlank() &&
                            !uiState.autumnEditOnly
                        ) {
                            stringResource(R.string.recommended_title)
                        } else {
                            "${uiState.selectedCategory.label} (${products.size})"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = if (uiState.isGridView) {
                            stringResource(R.string.view_grid)
                        } else {
                            stringResource(R.string.view_list)
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clickable(onClick = onToggleGridView)
                            .padding(horizontal = 4.dp, vertical = 8.dp)
                            .testTag("toggle_view_mode"),
                    )
                }
            }

            if (products.isEmpty()) {
                item(span = { GridItemSpan(columnCount) }) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.SearchOff,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(40.dp),
                        )
                        Text(
                            text = "No matching pieces found",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "Try adjusting your search or clearing active category filters.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        TextButton(
                            onClick = onClearFilters,
                            modifier = Modifier.testTag("clear_home_filters"),
                        ) {
                            Text("Reset filters")
                        }
                    }
                }
            } else if (uiState.isGridView) {
                items(
                    items = products,
                    key = { it.id },
                ) { product ->
                    val index = products.indexOf(product)
                    val startPad = if (columnCount == 2 && index % 2 == 0) 16.dp else if (columnCount == 3 && index % 3 == 0) 16.dp else 0.dp
                    val endPad = if (columnCount == 2 && index % 2 == 1) 16.dp else if (columnCount == 3 && index % 3 == 2) 16.dp else 0.dp
                    Box(modifier = Modifier.padding(start = startPad, end = endPad)) {
                        ProductGridCard(
                            product = product,
                            isFavorite = product.id in uiState.favoriteIds,
                            onProductClick = { onProductClick(product) },
                            onFavoriteClick = { onFavoriteClick(product) },
                        )
                    }
                }
            } else {
                items(
                    items = products,
                    key = { it.id },
                ) { product ->
                    Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                        ProductListCard(
                            product = product,
                            isFavorite = product.id in uiState.favoriteIds,
                            onProductClick = { onProductClick(product) },
                            onFavoriteClick = { onFavoriteClick(product) },
                        )
                    }
                }
            }
        }
    }
}
