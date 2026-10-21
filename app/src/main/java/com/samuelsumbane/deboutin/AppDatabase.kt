package com.samuelsumbane.deboutin

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.samuelsumbane.deboutin.data.dao.DebitDao
import com.samuelsumbane.deboutin.domain.entities.Debit

@Database(
    entities = [Debit::class],
    version = 1
)

abstract  class AppDatabase : RoomDatabase() {
    abstract fun debitDao(): DebitDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "deboutin_database"
                ).build().also { INSTANCE = it }
            }
    
    }
}