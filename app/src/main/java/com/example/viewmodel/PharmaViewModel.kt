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

    private val _dailyStudyCount = MutableStateFlow(2)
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
    val batches: List<List<ActiveIngredient>> = allIngredients.chunked(25)

    // Build the searchable text once, rather than lowercasing long descriptions on every keystroke.
    private data class SearchEntry(
        val ingredient: ActiveIngredient,
        val english: String,
        val arabic: String,
        val use: String,
        val category: String
    )

    private val searchIndex: List<SearchEntry> = allIngredients.map { item ->
        SearchEntry(
            ingredient = item,
            english = item.activeIngredientEn.lowercase(),
            arabic = item.activeIngredientAr.lowercase(),
            use = item.primaryUse.lowercase(),
            category = item.category.lowercase()
        )
    }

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
        _randomQuizItems.value = allIngredients.shuffled().take(12)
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
            val updated = if (current.contains(id)) current - id else current + id
            prefsManager.saveMasteredIds(updated)
            updated
        }
    }

    val todaysDrug: ActiveIngredient?
        get() = allIngredients.getOrNull((_currentStudyDay.value - 1) % allIngredients.size)

    val dailyStudyItems: List<ActiveIngredient>
        get() {
            val day = _currentStudyDay.value
            return (0 until _dailyStudyCount.value).map { offset ->
                allIngredients[(day - 1 + offset) % allIngredients.size]
            }
        }

    val filteredIngredients: List<ActiveIngredient>
        get() {
            if (_isRandomQuizMode.value) return _randomQuizItems.value
            if (_isBatchReviewMode.value) return batches.getOrNull(_selectedBatchIndex.value) ?: emptyList()
            if (_isDailyPlanMode.value) return dailyStudyItems

            val query = _searchQuery.value.trim().lowercase()
            val category = _selectedCategory.value
            val mode = _filterMode.value
            val mastered = _masteredIds.value

            return searchIndex.asSequence()
                .filter { entry ->
                    val item = entry.ingredient
                    val matchesCategory = category == null || item.category == category
                    val matchesMode = when (mode) {
                        FilterMode.ALL -> true
                        FilterMode.MASTERED -> item.id in mastered
                        FilterMode.PENDING -> item.id !in mastered
                    }
                    val matchesSearch = query.isEmpty() ||
                        entry.english.contains(query) ||
                        entry.arabic.contains(query) ||
                        entry.use.contains(query) ||
                        entry.category.contains(query)
                    matchesCategory && matchesMode && matchesSearch
                }
                .map { it.ingredient }
                .toList()
        }
}

enum class FilterMode {
    ALL,
    MASTERED,
    PENDING
}
