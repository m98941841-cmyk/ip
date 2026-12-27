package com.ios27.launcher.data

import android.content.Context
import android.content.SharedPreferences

class LauncherPreferences(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("ios27_launcher_prefs", Context.MODE_PRIVATE)

    var wallpaperIndex: Int
        get() = prefs.getInt("wallpaper_index", 0)
        set(value) = prefs.edit().putInt("wallpaper_index", value).apply()

    var isDarkMode: Boolean
        get() = prefs.getBoolean("is_dark_mode", true)
        set(value) = prefs.edit().putBoolean("is_dark_mode", value).apply()

    var showDynamicIsland: Boolean
        get() = prefs.getBoolean("show_dynamic_island", true)
        set(value) = prefs.edit().putBoolean("show_dynamic_island", value).apply()

    var blurEffectEnabled: Boolean
        get() = prefs.getBoolean("blur_effect_enabled", true)
        set(value) = prefs.edit().putBoolean("blur_effect_enabled", value).apply()

    var iconShapeSquircle: Boolean
        get() = prefs.getBoolean("icon_shape_squircle", true)
        set(value) = prefs.edit().putBoolean("icon_shape_squircle", value).apply()

    var gridSizeCols: Int
        get() = prefs.getInt("grid_size_cols", 4)
        set(value) = prefs.edit().putInt("grid_size_cols", value).apply()

    var wifiEnabled: Boolean
        get() = prefs.getBoolean("wifi_enabled", true)
        set(value) = prefs.edit().putBoolean("wifi_enabled", value).apply()

    var bluetoothEnabled: Boolean
        get() = prefs.getBoolean("bluetooth_enabled", true)
        set(value) = prefs.edit().putBoolean("bluetooth_enabled", value).apply()

    var airplaneMode: Boolean
        get() = prefs.getBoolean("airplane_mode", false)
        set(value) = prefs.edit().putBoolean("airplane_mode", value).apply()

    var cellularData: Boolean
        get() = prefs.getBoolean("cellular_data", true)
        set(value) = prefs.edit().putBoolean("cellular_data", value).apply()

    var brightnessLevel: Float
        get() = prefs.getFloat("brightness_level", 0.75f)
        set(value) = prefs.edit().putFloat("brightness_level", value).apply()

    var volumeLevel: Float
        get() = prefs.getFloat("volume_level", 0.6f)
        set(value) = prefs.edit().putFloat("volume_level", value).apply()

    var flashlightOn: Boolean
        get() = prefs.getBoolean("flashlight_on", false)
        set(value) = prefs.edit().putBoolean("flashlight_on", value).apply()

    var doNotDisturb: Boolean
        get() = prefs.getBoolean("do_not_disturb", false)
        set(value) = prefs.edit().putBoolean("do_not_disturb", value).apply()

    // Dynamic Charge Cycle Counter - persistent and updates every time phone charges
    var chargeCycleCount: Int
        get() = prefs.getInt("charge_cycle_count", 142)
        set(value) = prefs.edit().putInt("charge_cycle_count", value).apply()
}
