package com.ios27.launcher.ui.home

import androidx.compose.animation.*
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.ios27.launcher.data.AppInfo
import com.ios27.launcher.data.LauncherPreferences
import com.ios27.launcher.ui.components.*

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    apps: List<AppInfo>,
    dockApps: List<AppInfo>,
    prefs: LauncherPreferences,
    onAppClick: (AppInfo) -> Unit,
    onOpenControlCenter: () -> Unit,
    onOpenSpotlight: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(pageCount = { 3 })

    // Wallpaper Gradient Brush based on selected Index
    val wallpaperBrush = remember(prefs.wallpaperIndex) {
        when (prefs.wallpaperIndex) {
            1 -> Brush.verticalGradient(listOf(Color(0xFF0F2027), Color(0xFF203A43), Color(0xFF2C5364)))
            2 -> Brush.verticalGradient(listOf(Color(0xFF2E0854), Color(0xFF180B30), Color(0xFF000000)))
            3 -> Brush.verticalGradient(listOf(Color(0xFF8A2387), Color(0xFFE94057), Color(0xFFF27121)))
            4 -> Brush.verticalGradient(listOf(Color(0xFF0575E6), Color(0xFF00F260)))
            else -> Brush.verticalGradient(listOf(Color(0xFF1A2980), Color(0xFF26D0CE), Color(0xFF000000)))
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(wallpaperBrush)
            .pointerInput(Unit) {
                detectVerticalDragGestures { change, dragAmount ->
                    if (dragAmount > 30) {
                        // Swipe down -> Open Control Center
                        onOpenControlCenter()
                    } else if (dragAmount < -30) {
                        // Swipe up -> Spotlight Search
                        onOpenSpotlight()
                    }
                }
            }
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Dynamic Island Header
            if (prefs.showDynamicIsland) {
                IosDynamicIsland(
                    onControlCenterClick = onOpenControlCenter,
                    modifier = Modifier.statusBarsPadding()
                )
            } else {
                Spacer(modifier = Modifier.statusBarsPadding().height(16.dp))
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main ViewPager pages (Page 0: Widgets + Apps, Page 1: Apps Grid, Page 2: App Library)
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                when (page) {
                    0 -> PageWidgetsAndApps(
                        apps = apps.take(12),
                        onAppClick = onAppClick,
                        onSearchClick = onOpenSpotlight
                    )
                    1 -> PageAppsGrid(
                        apps = apps.drop(12).take(16),
                        onAppClick = onAppClick
                    )
                    2 -> AppLibraryScreen(
                        apps = apps,
                        onAppClick = onAppClick,
                        onSearchClick = onOpenSpotlight
                    )
                }
            }

            // Page Indicator Dots
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(3) { index ->
                    val isSelected = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(if (isSelected) 8.dp else 6.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) Color.White else Color.White.copy(alpha = 0.4f))
                    )
                }
            }

            // Bottom Pinned iOS Dock Bar
            IosDockBar(
                dockApps = dockApps,
                onAppClick = onAppClick,
                modifier = Modifier.navigationBarsPadding()
            )
        }
    }
}

@Composable
private fun PageWidgetsAndApps(
    apps: List<AppInfo>,
    onAppClick: (AppInfo) -> Unit,
    onSearchClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Smart Stack Widgets
        IosWeatherWidget()
        IosCalendarClockWidget()
        IosSearchBarWidget(onSearchClick = onSearchClick)

        // Apps Grid on Widget Page
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(apps) { app ->
                IosAppIcon(
                    app = app,
                    onClick = { onAppClick(app) }
                )
            }
        }
    }
}

@Composable
private fun PageAppsGrid(
    apps: List<AppInfo>,
    onAppClick: (AppInfo) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        items(apps) { app ->
            IosAppIcon(
                app = app,
                onClick = { onAppClick(app) }
            )
        }
    }
}
