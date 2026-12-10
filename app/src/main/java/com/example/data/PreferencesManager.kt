package com.example.data

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("pharma_mastered_prefs", Context.MODE_PRIVATE)

    fun getMasteredIds(): Set<Int> {
        val stringSet = prefs.getStringSet("mastered_ids", emptySet()) ?: emptySet()
        return stringSet.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun saveMasteredIds(ids: Set<Int>) {
        val stringSet = ids.map { it.toString() }.toSet()
        prefs.edit().putStringSet("mastered_ids", stringSet).apply()
    }

    fun getCurrentStudyDay(): Int {
        return prefs.getInt("current_study_day", 1)
    }

    fun saveCurrentStudyDay(day: Int) {
        prefs.edit().putInt("current_study_day", day).apply()
    }
}
