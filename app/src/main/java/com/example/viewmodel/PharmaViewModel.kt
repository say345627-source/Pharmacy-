package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.data.PharmaRepository
import com.example.data.PreferencesManager
import com.example.model.ActiveIngredient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PharmaViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsManager = PreferencesManager(application)

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()

    private val _filterMode = MutableStateFlow(FilterMode.ALL)
    val filterMode: StateFlow<FilterMode> = _filterMode.asStateFlow()

    private val _isDailyPlanMode = MutableStateFlow(false)
    val isDailyPlanMode: StateFlow<Boolean> = _isDailyPlanMode.asStateFlow()

    private val _currentStudyDay = MutableStateFlow(prefsManager.getCurrentStudyDay())
    val currentStudyDay: StateFlow<Int> = _currentStudyDay.asStateFlow()

    private val _masteredIds = MutableStateFlow(prefsManager.getMasteredIds())
    val masteredIds: StateFlow<Set<Int>> = _masteredIds.asStateFlow()

    val allIngredients: List<ActiveIngredient> = PharmaRepository.ingredients
    val categories: List<String> = PharmaRepository.categories

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedCategory(category: String?) {
        _selectedCategory.value = category
    }

    fun setFilterMode(mode: FilterMode) {
        _filterMode.value = mode
        if (_isDailyPlanMode.value) {
            _isDailyPlanMode.value = false
        }
    }

    fun setDailyPlanMode(enabled: Boolean) {
        _isDailyPlanMode.value = enabled
    }

    fun advanceStudyDay(total: Int) {
        _currentStudyDay.update { current ->
            val next = if (current < total) current + 1 else 1
            prefsManager.saveCurrentStudyDay(next)
            next
        }
    }

    fun setStudyDay(day: Int) {
        val clamped = day.coerceIn(1, allIngredients.size)
        _currentStudyDay.value = clamped
        prefsManager.saveCurrentStudyDay(clamped)
    }

    fun toggleMastered(id: Int) {
        _masteredIds.update { current ->
            val updated = if (current.contains(id)) {
                current - id
            } else {
                current + id
            }
            prefsManager.saveMasteredIds(updated)
            updated
        }
    }

    // Today's assigned drug based on current study day (1-indexed day maps to id or index)
    val todaysDrug: ActiveIngredient?
        get() {
            val day = _currentStudyDay.value
            return allIngredients.getOrNull((day - 1) % allIngredients.size)
        }

    // Cumulative review list (all drugs from Day 1 up to current day for spaced repetition review)
    val reviewList: List<ActiveIngredient>
        get() {
            val day = _currentStudyDay.value
            // Include up to current day items for cumulative review
            val count = day.coerceIn(1, allIngredients.size)
            return allIngredients.take(count)
        }

    val filteredIngredients: List<ActiveIngredient>
        get() {
            if (_isDailyPlanMode.value) {
                return reviewList
            }

            val query = _searchQuery.value.trim().lowercase()
            val cat = _selectedCategory.value
            val mode = _filterMode.value
            val mastered = _masteredIds.value

            return allIngredients.filter { item ->
                val matchesCategory = (cat == null || item.category == cat)
                val matchesMode = when (mode) {
                    FilterMode.ALL -> true
                    FilterMode.MASTERED -> mastered.contains(item.id)
                    FilterMode.PENDING -> !mastered.contains(item.id)
                }
                val matchesSearch = query.isEmpty() ||
                        item.activeIngredientEn.lowercase().contains(query) ||
                        item.activeIngredientAr.lowercase().contains(query) ||
                        item.primaryUse.lowercase().contains(query) ||
                        item.category.lowercase().contains(query)

                matchesCategory && matchesMode && matchesSearch
            }
        }
}

enum class FilterMode {
    ALL,
    MASTERED,
    PENDING
}
