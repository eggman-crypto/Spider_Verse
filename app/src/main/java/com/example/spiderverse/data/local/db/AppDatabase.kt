package com.example.spiderverse.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.spiderverse.data.local.db.dao.CatalogDao
import com.example.spiderverse.data.local.db.entities.CatalogEntity
import com.example.spiderverse.data.local.db.entities.FavoriteEntity
import com.example.spiderverse.data.local.db.entities.ProfileEntity

@Database(
    entities = [CatalogEntity::class, ProfileEntity::class, FavoriteEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun catalogDao(): CatalogDao

    companion object {
        @Volatile private var instance: AppDatabase? = null

        fun get(context: Context): AppDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext, AppDatabase::class.java, "spiderverse.db"
            ).build().also { instance = it }
        }
    }
}
