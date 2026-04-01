package com.example.financestare.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.financestare.data.model.Asset
import com.example.financestare.data.model.AssetCategory
import com.example.financestare.data.repository.FinanceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FinanceUiState(
    val stocks: List<Asset> = emptyList(),
    val cryptos: List<Asset> = emptyList(),
    val indices: List<Asset> = emptyList(),
    val watchlist: List<Asset> = emptyList()
)

class FinanceViewModel(private val repository: FinanceRepository) : ViewModel() {

    private val allAssets = repository.getAssets()

    val uiState: StateFlow<FinanceUiState> = repository.getWatchlistAssets()
        .map { watchlistAssets ->
            FinanceUiState(
                stocks = allAssets.filter { it.category == AssetCategory.STOCK },
                cryptos = allAssets.filter { it.category == AssetCategory.CRYPTO },
                indices = allAssets.filter { it.category == AssetCategory.INDEX },
                watchlist = watchlistAssets
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = FinanceUiState(
                stocks = allAssets.filter { it.category == AssetCategory.STOCK },
                cryptos = allAssets.filter { it.category == AssetCategory.CRYPTO },
                indices = allAssets.filter { it.category == AssetCategory.INDEX },
                watchlist = emptyList()
            )
        )

    fun toggleWatchlist(assetId: String, isCurrentlyWatched: Boolean) {
        viewModelScope.launch {
            if (isCurrentlyWatched) {
                repository.removeFromWatchlist(assetId)
            } else {
                repository.addToWatchlist(assetId)
            }
        }
    }
}

class FinanceViewModelFactory(private val repository: FinanceRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FinanceViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FinanceViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
