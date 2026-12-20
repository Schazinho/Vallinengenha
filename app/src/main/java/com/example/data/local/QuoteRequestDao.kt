package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteRequestDao {
  @Query("SELECT * FROM quote_requests ORDER BY createdAtMillis DESC")
  fun observeAll(): Flow<List<QuoteRequestEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insert(request: QuoteRequestEntity): Long

  @Query("DELETE FROM quote_requests WHERE id = :id")
  suspend fun deleteById(id: Long)
}
