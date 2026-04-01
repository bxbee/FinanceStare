package com.example.financestare.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WatchlistDao {
    @Query("SELECT * FROM watchlist")
    fun getWatchlist(): Flow<List<WatchlistEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToWatchlist(item: WatchlistEntity): Long

    @Delete
    suspend fun removeFromWatchlist(item: WatchlistEntity): Int
    
    @Query("SELECT EXISTS(SELECT * FROM watchlist WHERE id = :id)")
    fun isWatched(id: String): Flow<Boolean>
}
