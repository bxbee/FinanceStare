package com.example.financestare.data.repository

import com.example.financestare.data.MockData
import com.example.financestare.data.local.WatchlistDao
import com.example.financestare.data.local.WatchlistEntity
import com.example.financestare.data.model.Asset
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FinanceRepository(private val watchlistDao: WatchlistDao) {

    fun getAssets(): List<Asset> {
        return MockData.assets
    }

    fun getWatchlistAssets(): Flow<List<Asset>> {
        return watchlistDao.getWatchlist().map { entities ->
            val watchedIds = entities.map { it.id }.toSet()
            MockData.assets.filter { it.id in watchedIds }
        }
    }

    fun isWatched(assetId: String): Flow<Boolean> {
        return watchlistDao.isWatched(assetId)
    }

    suspend fun toggleWatchlist(asset: Asset) {
        // We'll read the current state. A simple way without a one-shot read is to try remove/add manually
        // But better yet, we can pass a boolean indicating current state from the UI if we know it.
        // Or we let the ViewModel decide based on current list.
    }

    suspend fun addToWatchlist(assetId: String) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            watchlistDao.addToWatchlist(WatchlistEntity(assetId))
        }
    }

    suspend fun removeFromWatchlist(assetId: String) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            watchlistDao.removeFromWatchlist(WatchlistEntity(assetId))
        }
    }
}
