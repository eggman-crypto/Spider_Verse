package com.example.spiderverse.data

import android.content.Context
import android.os.Build
import android.util.Patterns
import com.example.spiderverse.R
import com.example.spiderverse.data.local.db.AppDatabase
import com.example.spiderverse.data.local.db.entities.CatalogEntity
import com.example.spiderverse.data.local.db.entities.ProfileEntity
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Locale
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

enum class ThemeMode { SYSTEM, LIGHT, DARK }
enum class InterfaceLanguage(val tag: String) { RUSSIAN("ru"), ENGLISH("en") }

data class Session(val email: String?)

class SpiderRepository(context: Context) {
    private val dao = AppDatabase.get(context).catalogDao()
    private val prefs = context.getSharedPreferences("spiderverse", Context.MODE_PRIVATE)
    private val images = SampleData.catalog.associate { it.id to it.image }

    fun loadSession(): Session? = if (prefs.getBoolean("visited", false)) {
        Session(prefs.getString("email", null))
    } else {
        null
    }

    fun saveSession(session: Session) {
        prefs.edit().putBoolean("visited", true).putString("email", session.email).apply()
    }

    fun loadTheme(): ThemeMode = ThemeMode.entries.firstOrNull {
        it.name == prefs.getString("theme", null)
    } ?: ThemeMode.SYSTEM

    fun saveTheme(mode: ThemeMode) {
        prefs.edit().putString("theme", mode.name).apply()
    }

    fun loadLanguage(): InterfaceLanguage = InterfaceLanguage.entries.firstOrNull {
        it.tag == prefs.getString("language", null)
    } ?: InterfaceLanguage.RUSSIAN

    fun saveLanguage(language: InterfaceLanguage) {
        prefs.edit().putString("language", language.tag).apply()
    }

    suspend fun seedCatalog() = dao.seed(SampleData.catalog.mapIndexed { index, item ->
        CatalogEntity(
            item.id, item.kind.name, item.title, item.meta, item.description,
            normalizeSearch(listOf(item.title, item.meta, item.description, item.keywords).joinToString(" ")),
            index
        )
    })

    fun catalog(query: String, kind: ItemKind?) =
        dao.observeCatalog(normalizeSearch(query), kind?.name).map { records ->
            records.map { item ->
                CatalogItem(
                    item.id, item.title, item.meta, item.description,
                    images[item.id] ?: R.drawable.ic_network, ItemKind.valueOf(item.kind)
                )
            }
        }

    fun favorites(email: String) = dao.observeFavorites(email)

    suspend fun toggleFavorite(email: String, id: String) =
        dao.toggleFavorite(email, id, System.currentTimeMillis())

    suspend fun editNote(email: String, id: String, note: String) = dao.editNote(email, id, note.trim())

    suspend fun authenticate(email: String, password: String, create: Boolean): Int? =
        withContext(Dispatchers.IO) {
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) return@withContext R.string.invalid_email
            if (password.isBlank() || password.length !in 6..128) return@withContext R.string.invalid_password

            val existing = dao.profile(email)
            if (create) {
                if (existing != null) return@withContext R.string.account_exists
                val salt = ByteArray(16).also(SecureRandom()::nextBytes)
                val algorithm = if (Build.VERSION.SDK_INT >= 26) "PBKDF2WithHmacSHA256" else "PBKDF2WithHmacSHA1"
                val profile = ProfileEntity(email, salt, hash(password, salt, algorithm), algorithm)
                if (dao.register(profile) == -1L) R.string.account_exists else null
            } else if (existing == null || !MessageDigest.isEqual(
                    existing.passwordHash, hash(password, existing.salt, existing.algorithm)
                )
            ) {
                R.string.invalid_login
            } else {
                null
            }
        }

    private fun hash(password: String, salt: ByteArray, algorithm: String): ByteArray {
        val rounds = if (algorithm == "PBKDF2WithHmacSHA256") 600_000 else 1_300_000
        val spec = PBEKeySpec(password.toCharArray(), salt, rounds, 256)
        return try {
            SecretKeyFactory.getInstance(algorithm).generateSecret(spec).encoded
        } finally {
            spec.clearPassword()
        }
    }
}

fun normalizeSearch(value: String): String = value.trim().lowercase(Locale.ROOT).replace('ё', 'е')
