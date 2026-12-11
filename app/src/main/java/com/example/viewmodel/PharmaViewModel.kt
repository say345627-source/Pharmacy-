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

    private val _dailyStudyCount = MutableStateFlow(2) // default 2 items per day
    val dailyStudyCount: StateFlow<Int> = _dailyStudyCount.asStateFlow()

    private val _isBatchReviewMode = MutableStateFlow(false)
    val isBatchReviewMode: StateFlow<Boolean> = _isBatchReviewMode.asStateFlow()

    private val _selectedBatchIndex = MutableStateFlow(0)
    val selectedBatchIndex: StateFlow<Int> = _selectedBatchIndex.asStateFlow()

    private val _isRandomQuizMode = MutableStateFlow(false)
    val isRandomQuizMode: StateFlow<Boolean> = _isRandomQuizMode.asStateFlow()

    private val _randomQuizItems = MutableStateFlow<List<ActiveIngredient>>(emptyList())
    val randomQuizItems: StateFlow<List<ActiveIngredient>> = _randomQuizItems.asStateFlow()

    private val _currentStudyDay = MutableStateFlow(prefsManager.getCurrentStudyDay())
    val currentStudyDay: StateFlow<Int> = _currentStudyDay.asStateFlow()

    private val _masteredIds = MutableStateFlow(prefsManager.getMasteredIds())
    val masteredIds: StateFlow<Set<Int>> = _masteredIds.asStateFlow()

    val allIngredients: List<ActiveIngredient> = PharmaRepository.ingredients
    val categories: List<String> = PharmaRepository.categories

    // Split 350 items into batches of 25 items each (14 batches total)
    val batches: List<List<ActiveIngredient>> = allIngredients.chunked(25)

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedCategory(category: String?) {
        _selectedCategory.value = category
        resetModes()
    }

    fun setFilterMode(mode: FilterMode) {
        _filterMode.value = mode
        resetModes()
    }

    fun setDailyPlanMode(enabled: Boolean) {
        _isDailyPlanMode.value = enabled
        if (enabled) {
            _isBatchReviewMode.value = false
            _isRandomQuizMode.value = false
        }
    }

    fun setDailyStudyCount(count: Int) {
        _dailyStudyCount.value = count
    }

    fun setBatchReviewMode(enabled: Boolean, batchIndex: Int = 0) {
        _isBatchReviewMode.value = enabled
        _selectedBatchIndex.value = batchIndex
        if (enabled) {
            _isDailyPlanMode.value = false
            _isRandomQuizMode.value = false
        }
    }

    fun setSelectedBatchIndex(index: Int) {
        _selectedBatchIndex.value = index.coerceIn(0, batches.size - 1)
    }

    fun startRandomQuiz() {
        _randomQuizItems.value = allIngredients.shuffled().take(12) // 10 to 15 items (12 items)
        _isRandomQuizMode.value = true
        _isDailyPlanMode.value = false
        _isBatchReviewMode.value = false
    }

    fun exitRandomQuiz() {
        _isRandomQuizMode.value = false
    }

    private fun resetModes() {
        _isDailyPlanMode.value = false
        _isBatchReviewMode.value = false
        _isRandomQuizMode.value = false
    }

    fun advanceStudyProgress() {
        val count = _dailyStudyCount.value
        _currentStudyDay.update { current ->
            val next = if (current + count <= allIngredients.size) current + count else 1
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

    val todaysDrug: ActiveIngredient?
        get() {
            val day = _currentStudyDay.value
            return allIngredients.getOrNull((day - 1) % allIngredients.size)
        }

    val dailyStudyItems: List<ActiveIngredient>
        get() {
            val day = _currentStudyDay.value
            val count = _dailyStudyCount.value
            val list = mutableListOf<ActiveIngredient>()
            for (i in 0 until count) {
                val index = (day - 1 + i) % allIngredients.size
                list.add(allIngredients[index])
            }
            return list
        }

    val filteredIngredients: List<ActiveIngredient>
        get() {
            val query = _searchQuery.value.trim().lowercase()
            val mode = _filterMode.value
            val mastered = _masteredIds.value

            fun matchesFilters(item: ActiveIngredient): Boolean {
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
                return matchesMode && matchesSearch
            }

            if (_isRandomQuizMode.value) {
                return _randomQuizItems.value.filter { matchesFilters(it) }
            }
            if (_isBatchReviewMode.value) {
                val bIdx = _selectedBatchIndex.value
                val batchList = batches.getOrNull(bIdx) ?: emptyList()
                return batchList.filter { matchesFilters(it) }
            }
            if (_isDailyPlanMode.value) {
                return dailyStudyItems.filter { matchesFilters(it) }
            }

            val cat = _selectedCategory.value
            return allIngredients.filter { item ->
                val matchesCategory = (cat == null || item.category == cat)
                matchesCategory && matchesFilters(item)
            }
        }
}

enum class FilterMode {
    ALL,
    MASTERED,
    PENDING
}
