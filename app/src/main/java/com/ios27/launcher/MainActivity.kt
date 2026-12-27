package com.ios27.launcher

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ios27.launcher.data.AppInfo
import com.ios27.launcher.data.AppRepository
import com.ios27.launcher.data.LauncherPreferences
import com.ios27.launcher.ui.components.IosAssistiveTouch
import com.ios27.launcher.ui.components.IosHapticTouchMenu
import com.ios27.launcher.ui.components.IosHomeGestureBar
import com.ios27.launcher.ui.components.IosSiriGlowBar
import com.ios27.launcher.ui.controlcenter.ControlCenterOverlay
import com.ios27.launcher.ui.home.HomeScreen
import com.ios27.launcher.ui.home.IosRecentAppsScreen
import com.ios27.launcher.ui.home.SpotlightSearchScreen
import com.ios27.launcher.ui.lockscreen.IosLockScreen
import com.ios27.launcher.ui.notifications.IosNotificationCenter
import com.ios27.launcher.ui.settings.IosSettingsScreen
import com.ios27.launcher.ui.theme.Ios27LauncherTheme

class MainActivity : ComponentActivity() {

    private lateinit var appRepository: AppRepository
    private lateinit var prefs: LauncherPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        appRepository = AppRepository(this)
        prefs = LauncherPreferences(this)

        setContent {
            Ios27LauncherTheme(darkTheme = prefs.isDarkMode) {
                LauncherMainScreen()
            }
        }
    }

    @Composable
    private fun LauncherMainScreen() {
        val installedApps = remember { appRepository.getInstalledApps() }
        val dockApps = remember { appRepository.getIosBuiltInApps().take(4) }

        var showControlCenter by remember { mutableStateOf(false) }
        var showNotificationCenter by remember { mutableStateOf(false) }
        var showSpotlight by remember { mutableStateOf(false) }
        var showIosSettings by remember { mutableStateOf(false) }
        var showLockScreen by remember { mutableStateOf(false) }
        var showSiriGlow by remember { mutableStateOf(false) }
        var showRecentApps by remember { mutableStateOf(false) }
        var selectedHapticApp by remember { mutableStateOf<AppInfo?>(null) }

        // Back button intercepts overlay windows cleanly
        BackHandler(enabled = showControlCenter || showNotificationCenter || showSpotlight || showIosSettings || showLockScreen || showSiriGlow || showRecentApps || selectedHapticApp != null) {
            when {
                showControlCenter -> showControlCenter = false
                showNotificationCenter -> showNotificationCenter = false
                showSpotlight -> showSpotlight = false
                showIosSettings -> showIosSettings = false
                showLockScreen -> showLockScreen = false
                showSiriGlow -> showSiriGlow = false
                showRecentApps -> showRecentApps = false
                selectedHapticApp != null -> selectedHapticApp = null
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            // Main Home Screen
            HomeScreen(
                apps = installedApps,
                dockApps = dockApps,
                prefs = prefs,
                onAppClick = { app ->
                    appRepository.launchApp(app) {
                        showIosSettings = true
                    }
                },
                onOpenControlCenter = { showControlCenter = true },
                onOpenSpotlight = { showSpotlight = true }
            )

            // Bottom iOS Swipe Gesture Home & App Switcher Bar
            IosHomeGestureBar(
                onSwipeHome = {
                    showControlCenter = false
                    showNotificationCenter = false
                    showSpotlight = false
                    showIosSettings = false
                    showLockScreen = false
                    showSiriGlow = false
                    showRecentApps = false
                },
                onSwipeRecentApps = {
                    showRecentApps = true
                },
                modifier = Modifier.align(Alignment.BottomCenter)
            )

            // AssistiveTouch Floating Translucent Virtual Button
            IosAssistiveTouch(
                onHomeClick = {
                    showControlCenter = false
                    showNotificationCenter = false
                    showSpotlight = false
                    showIosSettings = false
                    showLockScreen = false
                    showSiriGlow = false
                    showRecentApps = false
                },
                onControlCenterClick = { showControlCenter = true },
                onNotificationCenterClick = { showNotificationCenter = true },
                onLockScreenClick = { showLockScreen = true },
                onSiriClick = { showSiriGlow = true }
            )

            // Control Center Overlay
            ControlCenterOverlay(
                visible = showControlCenter,
                onDismiss = { showControlCenter = false },
                prefs = prefs,
                onLaunchApp = { pkgName ->
                    showControlCenter = false
                    if (pkgName == "com.ios27.launcher.settings") {
                        showIosSettings = true
                    } else {
                        val app = installedApps.find { it.packageName == pkgName }
                        if (app != null) {
                            appRepository.launchApp(app) { showIosSettings = true }
                        }
                    }
                }
            )

            // Notification Center Overlay
            IosNotificationCenter(
                visible = showNotificationCenter,
                onDismiss = { showNotificationCenter = false }
            )

            // Spotlight Search Overlay
            SpotlightSearchScreen(
                visible = showSpotlight,
                apps = installedApps,
                onAppClick = { app ->
                    appRepository.launchApp(app) { showIosSettings = true }
                },
                onDismiss = { showSpotlight = false }
            )

            // Siri Rainbow Glow Bar Overlay
            IosSiriGlowBar(
                visible = showSiriGlow,
                onDismiss = { showSiriGlow = false }
            )

            // iOS Recent Apps Switcher Screen
            IosRecentAppsScreen(
                visible = showRecentApps,
                apps = installedApps,
                onAppClick = { app ->
                    appRepository.launchApp(app) { showIosSettings = true }
                },
                onDismiss = { showRecentApps = false }
            )

            // 3D/Haptic Touch App Context Menu
            IosHapticTouchMenu(
                targetApp = selectedHapticApp,
                onDismiss = { selectedHapticApp = null },
                onEditHomeScreen = {},
                onShareApp = { app ->
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, "Check out ${app.label} on iOS 27 Launcher!")
                    }
                    this@MainActivity.startActivity(Intent.createChooser(shareIntent, "Share App"))
                },
                onAppInfo = { app ->
                    val appInfoIntent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.parse("package:${app.packageName}")
                    }
                    this@MainActivity.startActivity(appInfoIntent)
                },
                onRemoveApp = {}
            )

            // Full iOS Settings Screen Overlay
            if (showIosSettings) {
                IosSettingsScreen(
                    prefs = prefs,
                    installedApps = installedApps,
                    onClose = { showIosSettings = false }
                )
            }

            // iOS Lock Screen & Always-On Display Overlay
            IosLockScreen(
                visible = showLockScreen,
                onUnlock = { showLockScreen = false },
                onOpenCamera = {
                    showLockScreen = false
                    val app = installedApps.find { it.packageName == "com.android.camera" }
                    if (app != null) {
                        appRepository.launchApp(app) { showIosSettings = true }
                    }
                }
            )
        }
    }
}
