package com.example.financestare.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.example.financestare.data.model.Asset
import com.example.financestare.viewmodel.FinanceViewModel

@Composable
fun HomeScreen(viewModel: FinanceViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp)
        ) {
            Text(
                text = "Dashboard",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            if (uiState.watchlist.isNotEmpty()) {
                CategorySection("Watchlist", uiState.watchlist, viewModel) { asset ->
                    viewModel.toggleWatchlist(asset.id, true)
                }
            }

            CategorySection("Top Stocks", uiState.stocks, viewModel) { asset ->
                val isWatched = uiState.watchlist.any { it.id == asset.id }
                viewModel.toggleWatchlist(asset.id, isWatched)
            }

            CategorySection("Cryptocurrencies", uiState.cryptos, viewModel) { asset ->
                val isWatched = uiState.watchlist.any { it.id == asset.id }
                viewModel.toggleWatchlist(asset.id, isWatched)
            }

            CategorySection("Market Indices", uiState.indices, viewModel) { asset ->
                val isWatched = uiState.watchlist.any { it.id == asset.id }
                viewModel.toggleWatchlist(asset.id, isWatched)
            }
        }
    }
}

@Composable
fun CategorySection(
    title: String,
    assets: List<Asset>,
    viewModel: FinanceViewModel,
    onToggleWatchlist: (Asset) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(assets) { asset ->
                val uiState by viewModel.uiState.collectAsState()
                val isWatched = uiState.watchlist.any { it.id == asset.id }
                AssetItem(asset = asset, isWatched = isWatched, onToggleWatchlist = { onToggleWatchlist(asset) })
            }
        }
    }
}

@Composable
fun AssetItem(
    asset: Asset,
    isWatched: Boolean,
    onToggleWatchlist: () -> Unit
) {
    val isPositive = asset.changePercent >= 0
    val changeColor = if (isPositive) Color(0xFF4CAF50) else Color(0xFFF44336)
    val changeSign = if (isPositive) "+" else ""

    Card(
        modifier = Modifier
            .width(160.dp)
            .height(180.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                SubcomposeAsyncImage(
                    model = asset.logoUrl,
                    contentDescription = "${asset.name} logo",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentScale = ContentScale.Inside,
                    error = {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(asset.name.take(1), color = Color.Black)
                        }
                    }
                )
                IconButton(
                    onClick = onToggleWatchlist,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = if (isWatched) Icons.Filled.Check else Icons.Filled.Add,
                        contentDescription = "Toggle Watchlist",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = asset.ticker,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                text = asset.name,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = "$${asset.price}",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "$changeSign${asset.changePercent}%",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = changeColor
                )
            }
        }
    }
}
