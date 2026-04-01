package com.example.financestare.data.model

data class Asset(
    val id: String,
    val name: String,
    val ticker: String,
    val price: Double,
    val changePercent: Double,
    val logoUrl: String,
    val category: AssetCategory
)

enum class AssetCategory {
    STOCK,
    CRYPTO,
    INDEX
}
