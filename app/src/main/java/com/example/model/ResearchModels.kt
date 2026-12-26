package com.example.model

enum class ConfidenceLevel(val label: String) {
    VERIFIED("Verified"),
    HIGH("High"),
    MEDIUM("Inferred"),
    UNVERIFIED("Unindexed")
}

enum class AccessTier(val label: String) {
    NATIVE("Native XOS"),
    NO_ROOT("No Root"),
    SHIZUKU("Shizuku / ADB"),
    ROOT_ONLY("Root Only")
}

enum class ActivityStatus(val label: String) {
    WORKS("Works"),
    MODEL_DEPENDENT("Model Dependent"),
    RESTRICTED("Restricted")
}

enum class AppCategory(val label: String) {
    ALL("All"),
    NO_ROOT("No Root"),
    SHIZUKU("Shizuku / ADB"),
    LAUNCHERS("Launchers"),
    VISUALS("Visuals & Widgets"),
    UTILITIES("Hidden Tools")
}

enum class StudioTab(val route: String) {
    OVERVIEW("overview"),
    METHODS("methods"),
    APPS("apps"),
    HIDDEN("hidden"),
    GUIDE("guide")
}

data class SpecItem(
    val id: String,
    val label: String,
    val value: String,
    val note: String
)

data class CreatorFinding(
    val id: String,
    val area: String,
    val summary: String,
    val likelyMethod: String,
    val confidence: ConfidenceLevel,
    val x6895Status: String
)

data class ReportSection(
    val number: String,
    val title: String,
    val subtitle: String,
    val targetTab: StudioTab
)

data class CustomizationMethod(
    val id: String,
    val category: String,
    val effect: String,
    val primaryTool: String,
    val developer: String,
    val accessTier: AccessTier,
    val confidence: ConfidenceLevel,
    val playStoreAvailable: Boolean,
    val requiresApk: Boolean,
    val android16Ready: String,
    val pricing: String,
    val howItWorks: String,
    val x6895Caveat: String,
    val setupSteps: List<String>,
    val alternatives: List<String>
)

data class AppRecommendation(
    val id: String,
    val name: String,
    val developer: String,
    val packageId: String,
    val officialUrl: String,
    val category: AppCategory,
    val accessTier: AccessTier,
    val pricing: String,
    val android16Note: String,
    val summary: String,
    val keyFeatures: List<String>,
    val installSteps: List<String>,
    val x6895Warning: String? = null
)

data class HiddenActivity(
    val id: String,
    val name: String,
    val packageName: String,
    val activityOrCommand: String,
    val category: String,
    val status: ActivityStatus,
    val description: String,
    val accessMethod: String,
    val note: String
)

data class SafetyWarning(
    val id: String,
    val title: String,
    val severity: String,
    val description: String
)

data class GuideStep(
    val id: String,
    val phase: String,
    val stepNumber: Int,
    val title: String,
    val summary: String,
    val actionDetail: String,
    val accessTier: AccessTier,
    val commandSnippet: String? = null,
    val estimatedMinutes: String
)

data class BlueprintSlot(
    val id: String,
    val layer: String,
    val recommendedTool: String,
    val settingHint: String
)
