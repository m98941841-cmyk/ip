package com.ios27.launcher.data

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ResolveInfo
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

class AppRepository(private val context: Context) {

    fun getInstalledApps(): List<AppInfo> {
        val packageManager = context.packageManager
        val mainIntent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        val resolvedApps: List<ResolveInfo> = try {
            packageManager.queryIntentActivities(mainIntent, 0)
        } catch (e: Exception) {
            emptyList()
        }

        val apps = mutableListOf<AppInfo>()
        val currentPackage = context.packageName

        for (resolveInfo in resolvedApps) {
            val packageName = resolveInfo.activityInfo.packageName
            if (packageName == currentPackage) continue // Exclude launcher itself from list if needed, or include as iOS Settings

            val label = resolveInfo.loadLabel(packageManager).toString()
            val icon = try {
                resolveInfo.loadIcon(packageManager)
            } catch (e: Exception) {
                null
            }

            val category = categorizeApp(packageName, label)
            val isSystem = (resolveInfo.activityInfo.applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_SYSTEM) != 0

            apps.add(
                AppInfo(
                    id = packageName,
                    label = label,
                    packageName = packageName,
                    icon = icon,
                    category = category,
                    isSystemApp = isSystem,
                    badgeCount = if (category == AppCategory.SOCIAL || category == AppCategory.UTILITIES) (1..5).random() else 0
                )
            )
        }

        // Add iOS 27 Built-in apps if not present
        val iosBuiltInApps = getIosBuiltInApps()
        val combinedApps = mutableListOf<AppInfo>()
        combinedApps.addAll(iosBuiltInApps)

        // Add resolved android apps that don't duplicate built-in names
        for (app in apps) {
            if (iosBuiltInApps.none { it.label.equals(app.label, ignoreCase = true) }) {
                combinedApps.add(app)
            }
        }

        return combinedApps.sortedBy { it.label }
    }

    private fun categorizeApp(packageName: String, label: String): AppCategory {
        val lowerPkg = packageName.lowercase()
        val lowerLbl = label.lowercase()

        return when {
            lowerPkg.contains("whatsapp") || lowerPkg.contains("telegram") || lowerPkg.contains("instagram") ||
                    lowerPkg.contains("facebook") || lowerPkg.contains("twitter") || lowerPkg.contains("x") ||
                    lowerPkg.contains("chat") || lowerPkg.contains("social") || lowerPkg.contains("message") -> AppCategory.SOCIAL

            lowerPkg.contains("game") || lowerPkg.contains("pubg") || lowerPkg.contains("clash") -> AppCategory.GAMES

            lowerPkg.contains("youtube") || lowerPkg.contains("netflix") || lowerPkg.contains("spotify") ||
                    lowerPkg.contains("music") || lowerPkg.contains("video") || lowerPkg.contains("media") -> AppCategory.ENTERTAINMENT

            lowerPkg.contains("doc") || lowerPkg.contains("sheet") || lowerPkg.contains("mail") ||
                    lowerPkg.contains("drive") || lowerPkg.contains("office") || lowerPkg.contains("note") -> AppCategory.PRODUCTIVITY

            lowerPkg.contains("photo") || lowerPkg.contains("gallery") || lowerPkg.contains("camera") ||
                    lowerPkg.contains("editor") || lowerPkg.contains("draw") -> AppCategory.CREATIVITY

            lowerPkg.contains("setting") || lowerPkg.contains("system") || lowerPkg.contains("android") -> AppCategory.SYSTEM

            else -> AppCategory.UTILITIES
        }
    }

    fun getIosBuiltInApps(): List<AppInfo> {
        return listOf(
            AppInfo(
                id = "ios_settings",
                label = "Settings",
                packageName = "com.ios27.launcher.settings",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF8E8E93),
                vectorIcon = Icons.Default.Settings,
                category = AppCategory.SYSTEM
            ),
            AppInfo(
                id = "ios_camera",
                label = "Camera",
                packageName = "com.android.camera",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF34C759),
                vectorIcon = Icons.Default.CameraAlt,
                category = AppCategory.CREATIVITY
            ),
            AppInfo(
                id = "ios_photos",
                label = "Photos",
                packageName = "com.google.android.apps.photos",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFFFF9500),
                vectorIcon = Icons.Default.PhotoLibrary,
                category = AppCategory.CREATIVITY
            ),
            AppInfo(
                id = "ios_phone",
                label = "Phone",
                packageName = "com.android.dialer",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF34C759),
                vectorIcon = Icons.Default.Phone,
                category = AppCategory.UTILITIES
            ),
            AppInfo(
                id = "ios_messages",
                label = "Messages",
                packageName = "com.google.android.apps.messaging",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF34C759),
                vectorIcon = Icons.Default.Message,
                badgeCount = 2,
                category = AppCategory.SOCIAL
            ),
            AppInfo(
                id = "ios_safari",
                label = "Safari",
                packageName = "com.android.chrome",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF007AFF),
                vectorIcon = Icons.Default.Explore,
                category = AppCategory.UTILITIES
            ),
            AppInfo(
                id = "ios_clock",
                label = "Clock",
                packageName = "com.google.android.deskclock",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF000000),
                vectorIcon = Icons.Default.AccessTime,
                category = AppCategory.UTILITIES
            ),
            AppInfo(
                id = "ios_weather",
                label = "Weather",
                packageName = "com.google.android.apps.weather",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF5AC8FA),
                vectorIcon = Icons.Default.WbSunny,
                category = AppCategory.UTILITIES
            ),
            AppInfo(
                id = "ios_appstore",
                label = "App Store",
                packageName = "com.android.vending",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF007AFF),
                vectorIcon = Icons.Default.ShoppingBag,
                category = AppCategory.UTILITIES
            ),
            AppInfo(
                id = "ios_calculator",
                label = "Calculator",
                packageName = "com.google.android.calculator",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFFFF9500),
                vectorIcon = Icons.Default.Calculate,
                category = AppCategory.UTILITIES
            ),
            AppInfo(
                id = "ios_music",
                label = "Music",
                packageName = "com.google.android.apps.youtube.music",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFFFF2D55),
                vectorIcon = Icons.Default.MusicNote,
                category = AppCategory.ENTERTAINMENT
            ),
            AppInfo(
                id = "ios_files",
                label = "Files",
                packageName = "com.google.android.documentsui",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF007AFF),
                vectorIcon = Icons.Default.Folder,
                category = AppCategory.PRODUCTIVITY
            ),
            AppInfo(
                id = "ios_notes",
                label = "Notes",
                packageName = "com.google.android.keep",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFFFFCC00),
                vectorIcon = Icons.Default.EditNote,
                category = AppCategory.PRODUCTIVITY
            ),
            AppInfo(
                id = "ios_maps",
                label = "Maps",
                packageName = "com.google.android.apps.maps",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF34C759),
                vectorIcon = Icons.Default.Map,
                category = AppCategory.UTILITIES
            ),
            AppInfo(
                id = "ios_health",
                label = "Health",
                packageName = "com.google.android.apps.fitness",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFFFF2D55),
                vectorIcon = Icons.Default.Favorite,
                category = AppCategory.UTILITIES
            ),
            AppInfo(
                id = "ios_mail",
                label = "Mail",
                packageName = "com.google.android.gm",
                isIosBuiltIn = true,
                iosIconBgColor = Color(0xFF007AFF),
                vectorIcon = Icons.Default.Email,
                category = AppCategory.PRODUCTIVITY
            )
        )
    }

    fun launchApp(app: AppInfo, onOpenIosSettings: () -> Unit) {
        if (app.packageName == "com.ios27.launcher.settings") {
            onOpenIosSettings()
            return
        }

        val packageManager = context.packageManager
        val launchIntent = packageManager.getLaunchIntentForPackage(app.packageName)
        if (launchIntent != null) {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(launchIntent)
        } else {
            // Fallback action if package not installed on device
            val mainIntent = Intent(Intent.ACTION_MAIN).apply {
                addCategory(Intent.CATEGORY_LAUNCHER)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            try {
                context.startActivity(mainIntent)
            } catch (e: Exception) {
                // Ignore
            }
        }
    }
}
