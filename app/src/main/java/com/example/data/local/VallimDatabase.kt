package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities = [QuoteRequestEntity::class],
  version = 1,
  exportSchema = false,
)
abstract class VallimDatabase : RoomDatabase() {
  abstract fun quoteRequestDao(): QuoteRequestDao

  companion object {
    @Volatile
    private var INSTANCE: VallimDatabase? = null

    fun getInstance(context: Context): VallimDatabase {
      return INSTANCE ?: synchronized(this) {
        INSTANCE ?: Room.databaseBuilder(
          context.applicationContext,
          VallimDatabase::class.java,
          "vallim_engenharia.db",
        ).build().also { INSTANCE = it }
      }
    }
  }
}
