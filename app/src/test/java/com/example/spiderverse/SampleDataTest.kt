package com.example.spiderverse

import org.junit.Test

import org.junit.Assert.*

/**
 * Локальный модульный тест: проверка целостности демонстрационных данных.
 */
class SampleDataTest {
    @Test
    fun charactersHaveUniqueIdentifiers() {
        val ids = com.example.spiderverse.data.SampleData.characters.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun filmsHavePosterAndTitle() {
        com.example.spiderverse.data.SampleData.films.forEach { film ->
            assertTrue(film.title.isNotBlank())
            assertTrue(film.poster != 0)
        }
    }
}
