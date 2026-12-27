package com.ios27.launcher.data

import android.graphics.drawable.Drawable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class AppInfo(
    val id: String,
    val label: String,
    val packageName: String,
    val icon: Drawable? = null,
    val category: AppCategory = AppCategory.UTILITIES,
    val isSystemApp: Boolean = false,
    val isIosBuiltIn: Boolean = false,
    val iosIconBgColor: Color = Color(0xFF007AFF),
    val vectorIcon: ImageVector? = null,
    val badgeCount: Int = 0
)

enum class AppCategory(val displayName: String) {
    SOCIAL("Social & Chat"),
    PRODUCTIVITY("Productivity"),
    UTILITIES("Utilities"),
    GAMES("Games"),
    ENTERTAINMENT("Entertainment"),
    CREATIVITY("Creativity"),
    SYSTEM("iOS System")
}
