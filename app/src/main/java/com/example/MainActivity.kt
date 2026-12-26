package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Terminal
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.StudioTab
import com.example.state.StudioViewModel
import com.example.ui.screens.AppsScreen
import com.example.ui.screens.GuideScreen
import com.example.ui.screens.HiddenScreen
import com.example.ui.screens.MethodsScreen
import com.example.ui.screens.OverviewScreen
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.XosStudioTheme
import kotlinx.coroutines.launch

private data class NavDestination(
    val tab: StudioTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val studioDestinations = listOf(
    NavDestination(StudioTab.OVERVIEW, R.string.nav_overview, Icons.Filled.Home, Icons.Outlined.Home),
    NavDestination(StudioTab.METHODS, R.string.nav_methods, Icons.Filled.Layers, Icons.Outlined.Layers),
    NavDestination(StudioTab.APPS, R.string.nav_apps, Icons.Filled.Apps, Icons.Outlined.Apps),
    NavDestination(StudioTab.HIDDEN, R.string.nav_hidden, Icons.Filled.Terminal, Icons.Outlined.Terminal),
    NavDestination(StudioTab.GUIDE, R.string.nav_guide, Icons.Filled.CheckCircle, Icons.Outlined.CheckCircle)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(ObsidianDeep.toArgb()),
            navigationBarStyle = SystemBarStyle.dark(ObsidianDeep.toArgb())
        )
        super.onCreate(savedInstanceState)
        setContent {
            XosStudioTheme {
                XosStudioApp()
            }
        }
    }
}

@Composable
private fun XosStudioApp(viewModel: StudioViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val copiedMsg = stringResource(R.string.copied_snackbar)

    val handleCopy: (String) -> Unit = { value ->
        clipboard.setText(AnnotatedString(value))
        scope.launch {
            snackbarHostState.showSnackbar(copiedMsg)
        }
    }

    val handleOpenUrl: (String) -> Unit = { url ->
        runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }.onFailure {
            scope.launch {
                snackbarHostState.showSnackbar("No browser found for this link")
            }
        }
    }

    if (state.selectedTab != StudioTab.OVERVIEW) {
        BackHandler { viewModel.selectTab(StudioTab.OVERVIEW) }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val useRail = maxWidth >= 840.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp
                    ) {
                        studioDestinations.forEach { dest ->
                            val selected = state.selectedTab == dest.tab
                            val label = stringResource(dest.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label, maxLines = 1) },
                                modifier = Modifier.testTag("nav_${dest.tab.route}"),
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        modifier = Modifier
                            .fillMaxHeight()
                            .statusBarsPadding(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        studioDestinations.forEach { dest ->
                            val selected = state.selectedTab == dest.tab
                            val label = stringResource(dest.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag("rail_${dest.tab.route}"),
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Crossfade(
                        targetState = state.selectedTab,
                        animationSpec = tween(durationMillis = 180),
                        label = "tab_crossfade"
                    ) { tab ->
                        when (tab) {
                            StudioTab.OVERVIEW -> OverviewScreen(
                                completedCount = state.completedCount,
                                totalSteps = state.totalSteps,
                                onNavigateTab = viewModel::selectTab,
                                onOpenUrl = handleOpenUrl
                            )
                            StudioTab.METHODS -> MethodsScreen(
                                methods = state.filteredMethods,
                                selectedTier = state.methodTierFilter,
                                expandedMethodId = state.expandedMethodId,
                                onSelectTier = viewModel::selectMethodTier,
                                onToggleExpand = viewModel::toggleMethodExpanded
                            )
                            StudioTab.APPS -> AppsScreen(
                                apps = state.filteredApps,
                                searchQuery = state.appSearchQuery,
                                selectedCategory = state.appCategoryFilter,
                                expandedAppId = state.expandedAppId,
                                onSearchChange = viewModel::updateAppSearch,
                                onSelectCategory = viewModel::selectAppCategory,
                                onToggleExpand = viewModel::toggleAppExpanded,
                                onOpenUrl = handleOpenUrl,
                                onCopy = handleCopy
                            )
                            StudioTab.HIDDEN -> HiddenScreen(
                                activities = state.filteredHiddenActivities,
                                searchQuery = state.hiddenSearchQuery,
                                onSearchChange = viewModel::updateHiddenSearch,
                                onCopy = handleCopy
                            )
                            StudioTab.GUIDE -> GuideScreen(
                                completedStepIds = state.completedStepIds,
                                onToggleStep = viewModel::toggleStepCompleted,
                                onResetProgress = viewModel::resetProgress,
                                onCopy = handleCopy
                            )
                        }
                    }
                }
            }
        }
    }
}
