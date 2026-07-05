package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.example.data.DoctorData
import com.example.data.MediaItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class DoctorTab {
    HOME,
    MY_LIST,
    SEASONS,
    ABOUT
}

class DoctorViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("doctor_plus_prefs", Context.MODE_PRIVATE)

    private val _currentTab = MutableStateFlow(DoctorTab.HOME)
    val currentTab: StateFlow<DoctorTab> = _currentTab.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _favoriteIds = MutableStateFlow<Set<String>>(emptySet())
    val favoriteIds: StateFlow<Set<String>> = _favoriteIds.asStateFlow()

    private val _selectedItem = MutableStateFlow<MediaItem?>(null)
    val selectedItem: StateFlow<MediaItem?> = _selectedItem.asStateFlow()

    init {
        // Load favorites
        val savedFavs = prefs.getStringSet("favorites", emptySet()) ?: emptySet()
        _favoriteIds.value = savedFavs
    }

    fun selectTab(tab: DoctorTab) {
        _currentTab.value = tab
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleFavorite(itemId: String) {
        val current = _favoriteIds.value.toMutableSet()
        if (current.contains(itemId)) {
            current.remove(itemId)
        } else {
            current.add(itemId)
        }
        _favoriteIds.value = current
        prefs.edit().putStringSet("favorites", current).apply()
    }

    fun selectItem(item: MediaItem?) {
        _selectedItem.value = item
    }

    fun getFilteredEpisodes(): List<MediaItem> {
        val query = _searchQuery.value.trim().lowercase()
        val all = DoctorData.episodes
        if (query.isEmpty()) return all

        return all.filter {
            it.title.lowercase().contains(query) ||
            it.description.lowercase().contains(query) ||
            it.longDescription.lowercase().contains(query) ||
            it.category.lowercase().contains(query)
        }
    }

    fun getFavoriteEpisodes(): List<MediaItem> {
        val favs = _favoriteIds.value
        return DoctorData.episodes.filter { favs.contains(it.id) }
    }
}
