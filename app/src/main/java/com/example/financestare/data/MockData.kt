package com.example.financestare.data

import com.example.financestare.data.model.Asset
import com.example.financestare.data.model.AssetCategory

object MockData {
    val assets = listOf(
        Asset(
            id = "AAPL",
            name = "Apple Inc.",
            ticker = "AAPL",
            price = 173.50,
            changePercent = 1.25,
            logoUrl = "https://logo.clearbit.com/apple.com",
            category = AssetCategory.STOCK
        ),
        Asset(
            id = "MSFT",
            name = "Microsoft Corp.",
            ticker = "MSFT",
            price = 420.55,
            changePercent = 0.85,
            logoUrl = "https://logo.clearbit.com/microsoft.com",
            category = AssetCategory.STOCK
        ),
        Asset(
            id = "GOOGL",
            name = "Alphabet Inc.",
            ticker = "GOOGL",
            price = 155.80,
            changePercent = -0.45,
            logoUrl = "https://logo.clearbit.com/google.com",
            category = AssetCategory.STOCK
        ),
        Asset(
            id = "TSLA",
            name = "Tesla Inc.",
            ticker = "TSLA",
            price = 188.10,
            changePercent = -2.10,
            logoUrl = "https://logo.clearbit.com/tesla.com",
            category = AssetCategory.STOCK
        ),
        Asset(
            id = "BTC",
            name = "Bitcoin",
            ticker = "BTC",
            price = 68000.00,
            changePercent = 4.20,
            logoUrl = "https://assets.coingecko.com/coins/images/1/large/bitcoin.png",
            category = AssetCategory.CRYPTO
        ),
        Asset(
            id = "ETH",
            name = "Ethereum",
            ticker = "ETH",
            price = 3500.50,
            changePercent = 2.80,
            logoUrl = "https://assets.coingecko.com/coins/images/279/large/ethereum.png",
            category = AssetCategory.CRYPTO
        ),
        Asset(
            id = "SOL",
            name = "Solana",
            ticker = "SOL",
            price = 150.25,
            changePercent = -1.15,
            logoUrl = "https://assets.coingecko.com/coins/images/4128/large/solana.png",
            category = AssetCategory.CRYPTO
        ),
        Asset(
            id = "SPX",
            name = "S&P 500",
            ticker = "^GSPC",
            price = 5100.00,
            changePercent = 0.50,
            logoUrl = "https://logo.clearbit.com/spglobal.com",
            category = AssetCategory.INDEX
        ),
        Asset(
            id = "NDX",
            name = "Nasdaq 100",
            ticker = "^NDX",
            price = 18000.20,
            changePercent = 0.75,
            logoUrl = "https://logo.clearbit.com/nasdaq.com",
            category = AssetCategory.INDEX
        ),
        Asset(
            id = "DJI",
            name = "Dow Jones",
            ticker = "^DJI",
            price = 39000.10,
            changePercent = -0.10,
            logoUrl = "https://logo.clearbit.com/wsj.com",
            category = AssetCategory.INDEX
        )
    )
}
