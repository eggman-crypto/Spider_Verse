package com.example.spiderverse.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.example.spiderverse.data.local.db.entities.CatalogEntity
import com.example.spiderverse.data.local.db.entities.FavoriteEntity
import com.example.spiderverse.data.local.db.entities.ProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CatalogDao {
    @Upsert
    suspend fun seed(items: List<CatalogEntity>)

    @Query("SELECT * FROM catalog WHERE (:kind IS NULL OR kind = :kind) AND instr(searchText, :query) > 0 ORDER BY position")
    fun observeCatalog(query: String, kind: String?): Flow<List<CatalogEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun register(profile: ProfileEntity): Long

    @Query("SELECT * FROM profiles WHERE email = :email")
    suspend fun profile(email: String): ProfileEntity?

    @Query("SELECT * FROM favorites WHERE email = :email ORDER BY savedAt DESC, itemId")
    fun observeFavorites(email: String): Flow<List<FavoriteEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE email = :email AND itemId = :id")
    suspend fun deleteFavorite(email: String, id: String): Int

    @Query("UPDATE favorites SET note = :note WHERE email = :email AND itemId = :id")
    suspend fun editNote(email: String, id: String, note: String)

    @Transaction
    suspend fun toggleFavorite(email: String, id: String, now: Long) {
        if (deleteFavorite(email, id) == 0) {
            addFavorite(FavoriteEntity(email, id, now))
        }
    }
}
