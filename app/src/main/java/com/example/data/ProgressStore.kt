package com.example.data

import android.content.Context
import android.content.SharedPreferences

class ProgressStore(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadCompletedStepIds(): Set<String> =
        prefs.getStringSet(KEY_COMPLETED_STEPS, emptySet())?.toSet() ?: emptySet()

    fun saveCompletedStepIds(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_COMPLETED_STEPS, ids).apply()
    }

    fun clearAll() {
        prefs.edit().remove(KEY_COMPLETED_STEPS).apply()
    }

    companion object {
        private const val PREFS_NAME = "xos_studio_progress"
        private const val KEY_COMPLETED_STEPS = "completed_guide_steps"
    }
}
