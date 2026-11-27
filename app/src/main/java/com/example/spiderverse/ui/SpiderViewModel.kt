package com.example.spiderverse.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.spiderverse.R
import com.example.spiderverse.data.InterfaceLanguage
import com.example.spiderverse.data.ItemKind
import com.example.spiderverse.data.Session
import com.example.spiderverse.data.SpiderRepository
import com.example.spiderverse.data.ThemeMode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class SpiderViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = SpiderRepository(application)
    private val _session = MutableStateFlow(repository.loadSession())
    val session = _session.asStateFlow()
    private val _theme = MutableStateFlow(repository.loadTheme())
    val theme = _theme.asStateFlow()
    private val _language = MutableStateFlow(repository.loadLanguage())
    val language = _language.asStateFlow()
    private val _busy = MutableStateFlow(false)
    val busy = _busy.asStateFlow()
    private val _authError = MutableStateFlow<Int?>(null)
    val authError = _authError.asStateFlow()
    private val _storageError = MutableStateFlow<Int?>(null)
    val storageError = _storageError.asStateFlow()
    private val search = MutableStateFlow("" to (null as ItemKind?))

    val catalog = repository.catalog("", null)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val results = search.flatMapLatest { (query, kind) -> repository.catalog(query, kind) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val favorites = session.flatMapLatest { current ->
        current?.email?.let(repository::favorites) ?: flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    init {
        save { repository.seedCatalog() }
    }

    fun setSearch(query: String, kind: ItemKind?) {
        search.value = query to kind
    }

    fun setTheme(mode: ThemeMode) {
        repository.saveTheme(mode)
        _theme.value = mode
    }

    fun setLanguage(language: InterfaceLanguage) {
        repository.saveLanguage(language)
        _language.value = language
    }

    fun guest() = updateSession(Session(null))

    fun authenticate(emailInput: String, password: String, create: Boolean, onSuccess: () -> Unit) {
        if (_busy.value) return
        val email = emailInput.trim().lowercase(java.util.Locale.ROOT)
        _busy.value = true
        _authError.value = null
        viewModelScope.launch {
            try {
                val error = repository.authenticate(email, password, create)
                if (error == null) {
                    updateSession(Session(email))
                    onSuccess()
                } else {
                    _authError.value = error
                }
            } catch (failure: CancellationException) {
                throw failure
            } catch (_: Exception) {
                _authError.value = R.string.storage_error
            } finally {
                _busy.value = false
            }
        }
    }

    fun clearAuthError() { _authError.value = null }
    fun clearStorageError() { _storageError.value = null }

    fun toggleFavorite(id: String) {
        val email = session.value?.email ?: return
        save { repository.toggleFavorite(email, id) }
    }

    fun editNote(id: String, note: String) {
        val email = session.value?.email ?: return
        save { repository.editNote(email, id, note) }
    }

    private fun updateSession(current: Session) {
        repository.saveSession(current)
        _session.value = current
        clearAuthError()
    }

    private fun save(block: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                block()
            } catch (failure: CancellationException) {
                throw failure
            } catch (_: Exception) {
                _storageError.value = R.string.storage_error
            }
        }
    }
}
