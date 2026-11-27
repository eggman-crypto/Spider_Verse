package com.example.spiderverse

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.spiderverse.data.local.db.AppDatabase
import com.example.spiderverse.data.local.db.entities.CatalogEntity
import com.example.spiderverse.data.local.db.entities.ProfileEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CatalogStorageTest {
    @Test
    fun notesAndFavoritesAreScopedToTheProfile() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        try {
            val dao = database.catalogDao()
            val first = "first@example.com"
            val second = "second@example.com"
            for (email in listOf(first, second)) {
                dao.register(ProfileEntity(email, byteArrayOf(0), byteArrayOf(0), "test"))
            }
            val item = CatalogEntity("film_1", "FILM", "Фильм", "2004", "Сюжет", "фильм 2004", 0)
            dao.seed(listOf(item))
            assertEquals(listOf(item), dao.observeCatalog("2004", "FILM").first())

            dao.toggleFavorite(first, item.id, 1L)
            dao.editNote(first, item.id, "Пересмотреть")
            dao.seed(listOf(item.copy(description = "Обновлённый сюжет")))
            assertEquals("Пересмотреть", dao.observeFavorites(first).first().single().note)
            assertTrue(dao.observeFavorites(second).first().isEmpty())

            dao.toggleFavorite(first, item.id, 2L)
            assertTrue(dao.observeFavorites(first).first().isEmpty())
        } finally {
            database.close()
        }
    }
}
