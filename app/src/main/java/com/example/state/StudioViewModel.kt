package com.example.state

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.data.AppsRepository
import com.example.data.HiddenAndGuideRepository
import com.example.data.ProgressStore
import com.example.data.ResearchRepository
import com.example.model.AccessTier
import com.example.model.AppCategory
import com.example.model.AppRecommendation
import com.example.model.CustomizationMethod
import com.example.model.HiddenActivity
import com.example.model.StudioTab
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class StudioUiState(
    val selectedTab: StudioTab = StudioTab.OVERVIEW,
    val methodTierFilter: AccessTier? = null,
    val expandedMethodId: String? = "m_icons",
    val appSearchQuery: String = "",
    val appCategoryFilter: AppCategory = AppCategory.ALL,
    val expandedAppId: String? = null,
    val hiddenSearchQuery: String = "",
    val completedStepIds: Set<String> = emptySet()
) {
    val filteredMethods: List<CustomizationMethod>
        get() = if (methodTierFilter == null) {
            ResearchRepository.customizationMethods
        } else {
            ResearchRepository.customizationMethods.filter { it.accessTier == methodTierFilter }
        }

    val filteredApps: List<AppRecommendation>
        get() = AppsRepository.allApps.filter { app ->
            val matchesCategory = when (appCategoryFilter) {
                AppCategory.ALL -> true
                AppCategory.NO_ROOT -> app.accessTier == AccessTier.NO_ROOT
                AppCategory.SHIZUKU -> app.accessTier == AccessTier.SHIZUKU
                else -> app.category == appCategoryFilter
            }
            val q = appSearchQuery.trim()
            val matchesQuery = q.isEmpty() ||
                app.name.contains(q, ignoreCase = true) ||
                app.developer.contains(q, ignoreCase = true) ||
                app.summary.contains(q, ignoreCase = true)
            matchesCategory && matchesQuery
        }

    val filteredHiddenActivities: List<HiddenActivity>
        get() {
            val q = hiddenSearchQuery.trim()
            return if (q.isEmpty()) {
                HiddenAndGuideRepository.hiddenActivities
            } else {
                HiddenAndGuideRepository.hiddenActivities.filter { item ->
                    item.name.contains(q, ignoreCase = true) ||
                        item.category.contains(q, ignoreCase = true) ||
                        item.packageName.contains(q, ignoreCase = true) ||
                        item.description.contains(q, ignoreCase = true)
                }
            }
        }

    val totalSteps: Int get() = HiddenAndGuideRepository.guideSteps.size
    val completedCount: Int get() = completedStepIds.size
    val progressFraction: Float
        get() = if (totalSteps == 0) 0f else completedCount.toFloat() / totalSteps.toFloat()
}

class StudioViewModel(application: Application) : AndroidViewModel(application) {
    private val progressStore = ProgressStore(application.applicationContext)

    private val _uiState = MutableStateFlow(
        StudioUiState(completedStepIds = progressStore.loadCompletedStepIds())
    )
    val uiState: StateFlow<StudioUiState> = _uiState.asStateFlow()

    fun selectTab(tab: StudioTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun selectMethodTier(tier: AccessTier?) {
        _uiState.update { it.copy(methodTierFilter = if (it.methodTierFilter == tier) null else tier) }
    }

    fun toggleMethodExpanded(id: String) {
        _uiState.update {
            it.copy(expandedMethodId = if (it.expandedMethodId == id) null else id)
        }
    }

    fun updateAppSearch(query: String) {
        _uiState.update { it.copy(appSearchQuery = query) }
    }

    fun selectAppCategory(category: AppCategory) {
        _uiState.update { it.copy(appCategoryFilter = category) }
    }

    fun toggleAppExpanded(id: String) {
        _uiState.update {
            it.copy(expandedAppId = if (it.expandedAppId == id) null else id)
        }
    }

    fun updateHiddenSearch(query: String) {
        _uiState.update { it.copy(hiddenSearchQuery = query) }
    }

    fun toggleStepCompleted(stepId: String) {
        _uiState.update { state ->
            val updated = state.completedStepIds.toMutableSet().apply {
                if (contains(stepId)) remove(stepId) else add(stepId)
            }.toSet()
            progressStore.saveCompletedStepIds(updated)
            state.copy(completedStepIds = updated)
        }
    }

    fun resetProgress() {
        progressStore.clearAll()
        _uiState.update { it.copy(completedStepIds = emptySet()) }
    }
}
