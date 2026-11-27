package com.example.spiderverse.data.local.db.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class ProfileEntity(
    @PrimaryKey val email: String,
    val salt: ByteArray,
    val passwordHash: ByteArray,
    val algorithm: String
)

@Entity(tableName = "catalog")
data class CatalogEntity(
    @PrimaryKey val id: String,
    val kind: String,
    val title: String,
    val meta: String,
    val description: String,
    val searchText: String,
    val position: Int
)

@Entity(
    tableName = "favorites",
    primaryKeys = ["email", "itemId"],
    foreignKeys = [
        ForeignKey(
            entity = ProfileEntity::class, parentColumns = ["email"], childColumns = ["email"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = CatalogEntity::class, parentColumns = ["id"], childColumns = ["itemId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("itemId")]
)
data class FavoriteEntity(
    val email: String,
    val itemId: String,
    val savedAt: Long,
    val note: String = ""
)
