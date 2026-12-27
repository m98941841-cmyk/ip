package com.ios27.launcher.ui.settings

import android.content.Intent
import android.content.IntentFilter
import android.provider.Settings
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ios27.launcher.data.AppInfo
import com.ios27.launcher.data.BatteryChargeReceiver
import com.ios27.launcher.data.LauncherPreferences

enum class SettingsSubScreen {
    MAIN,
    ABOUT,
    WIFI,
    BLUETOOTH,
    DISPLAY,
    WALLPAPER,
    BATTERY,
    GENERAL,
    APPS
}

@Composable
fun IosSettingsScreen(
    prefs: LauncherPreferences,
    installedApps: List<AppInfo>,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    var currentSubScreen by remember { mutableStateOf(SettingsSubScreen.MAIN) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF000000))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // iOS Settings Navigation Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1C1C1E))
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (currentSubScreen != SettingsSubScreen.MAIN) {
                    Row(
                        modifier = Modifier.clickable { currentSubScreen = SettingsSubScreen.MAIN },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                            contentDescription = "Back",
                            tint = Color(0xFF007AFF),
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Settings",
                            color = Color(0xFF007AFF),
                            fontSize = 17.sp
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(40.dp))
                }

                Text(
                    text = when (currentSubScreen) {
                        SettingsSubScreen.MAIN -> "Settings"
                        SettingsSubScreen.ABOUT -> "About"
                        SettingsSubScreen.WIFI -> "Wi-Fi"
                        SettingsSubScreen.BLUETOOTH -> "Bluetooth"
                        SettingsSubScreen.DISPLAY -> "Display & Brightness"
                        SettingsSubScreen.WALLPAPER -> "Wallpaper"
                        SettingsSubScreen.BATTERY -> "Battery Health & Cycles"
                        SettingsSubScreen.GENERAL -> "General"
                        SettingsSubScreen.APPS -> "Apps"
                    },
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Done",
                    color = Color(0xFF007AFF),
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable(onClick = onClose)
                )
            }

            // Sub-Screen Content
            Crossfade(targetState = currentSubScreen, label = "SettingsNav") { subScreen ->
                when (subScreen) {
                    SettingsSubScreen.MAIN -> SettingsMainView(
                        prefs = prefs,
                        onNavigate = { currentSubScreen = it }
                    )
                    SettingsSubScreen.ABOUT -> SettingsAboutView()
                    SettingsSubScreen.WIFI -> SettingsWifiView(prefs)
                    SettingsSubScreen.BLUETOOTH -> SettingsBluetoothView(prefs)
                    SettingsSubScreen.DISPLAY -> SettingsDisplayView(prefs)
                    SettingsSubScreen.WALLPAPER -> SettingsWallpaperView(prefs)
                    SettingsSubScreen.BATTERY -> SettingsBatteryView(prefs)
                    SettingsSubScreen.GENERAL -> SettingsGeneralView(onNavigate = { currentSubScreen = it })
                    SettingsSubScreen.APPS -> SettingsAppsView(installedApps)
                }
            }
        }
    }
}

@Composable
private fun SettingsMainView(
    prefs: LauncherPreferences,
    onNavigate: (SettingsSubScreen) -> Unit
) {
    var wifiOn by remember { mutableStateOf(prefs.wifiEnabled) }
    var btOn by remember { mutableStateOf(prefs.bluetoothEnabled) }
    var airplaneOn by remember { mutableStateOf(prefs.airplaneMode) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Spacer(modifier = Modifier.height(8.dp)) }

        // Apple ID Header Card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF8E8E93)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "iOS",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "Apple User",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Apple ID, iCloud+, Media & Purchases",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        // Connectivity Section
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column {
                    SettingsSwitchRow(
                        icon = Icons.Default.AirplanemodeActive,
                        iconBg = Color(0xFFFF9500),
                        title = "Airplane Mode",
                        checked = airplaneOn,
                        onCheckedChange = {
                            airplaneOn = it
                            prefs.airplaneMode = it
                        }
                    )
                    HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                    SettingsNavigationRow(
                        icon = Icons.Default.Wifi,
                        iconBg = Color(0xFF007AFF),
                        title = "Wi-Fi",
                        subtitle = if (wifiOn) "Home_5G" else "Off",
                        onClick = { onNavigate(SettingsSubScreen.WIFI) }
                    )
                    HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                    SettingsNavigationRow(
                        icon = Icons.Default.Bluetooth,
                        iconBg = Color(0xFF007AFF),
                        title = "Bluetooth",
                        subtitle = if (btOn) "On" else "Off",
                        onClick = { onNavigate(SettingsSubScreen.BLUETOOTH) }
                    )
                }
            }
        }

        // General & Preferences Section
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column {
                    SettingsNavigationRow(
                        icon = Icons.Default.Settings,
                        iconBg = Color(0xFF8E8E93),
                        title = "General",
                        subtitle = "iOS 27.0.0",
                        onClick = { onNavigate(SettingsSubScreen.GENERAL) }
                    )
                    HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                    SettingsNavigationRow(
                        icon = Icons.Default.DisplaySettings,
                        iconBg = Color(0xFF007AFF),
                        title = "Display & Brightness",
                        onClick = { onNavigate(SettingsSubScreen.DISPLAY) }
                    )
                    HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                    SettingsNavigationRow(
                        icon = Icons.Default.Wallpaper,
                        iconBg = Color(0xFF5AC8FA),
                        title = "Wallpaper",
                        subtitle = "iOS 27 Dynamic",
                        onClick = { onNavigate(SettingsSubScreen.WALLPAPER) }
                    )
                    HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                    SettingsNavigationRow(
                        icon = Icons.Default.BatteryFull,
                        iconBg = Color(0xFF34C759),
                        title = "Battery & Charge Cycles",
                        subtitle = "100% • ${prefs.chargeCycleCount} Cycles",
                        onClick = { onNavigate(SettingsSubScreen.BATTERY) }
                    )
                }
            }
        }

        // Apps Section
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                shape = RoundedCornerShape(14.dp)
            ) {
                SettingsNavigationRow(
                    icon = Icons.Default.Apps,
                    iconBg = Color(0xFFAF52DE),
                    title = "Apps & Permissions",
                    subtitle = "Manage Apps",
                    onClick = { onNavigate(SettingsSubScreen.APPS) }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

@Composable
private fun SettingsAboutView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                AboutInfoItem("Name", "iPhone 17 Pro Max")
                HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                AboutInfoItem("iOS Version", "27.0.0 (Build 27A500)")
                HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                AboutInfoItem("Model Name", "iPhone 17 Pro Max")
                HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                AboutInfoItem("Model Number", "A3106")
                HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                AboutInfoItem("Serial Number", "F2LXX00127")
                HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                AboutInfoItem("Capacity", "512 GB")
                HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                AboutInfoItem("Available", "384.2 GB")
            }
        }
    }
}

@Composable
private fun AboutInfoItem(title: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = title, color = Color.White, fontSize = 16.sp)
        Text(text = value, color = Color.Gray, fontSize = 16.sp)
    }
}

@Composable
private fun SettingsWifiView(prefs: LauncherPreferences) {
    var wifiOn by remember { mutableStateOf(prefs.wifiEnabled) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
            shape = RoundedCornerShape(14.dp)
        ) {
            SettingsSwitchRow(
                icon = Icons.Default.Wifi,
                iconBg = Color(0xFF007AFF),
                title = "Wi-Fi",
                checked = wifiOn,
                onCheckedChange = {
                    wifiOn = it
                    prefs.wifiEnabled = it
                    try {
                        val intent = Intent(Settings.ACTION_WIFI_SETTINGS)
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        context.startActivity(intent)
                    } catch (e: Exception) {}
                }
            )
        }

        if (wifiOn) {
            Text(
                text = "MY NETWORKS",
                color = Color.Gray,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column {
                    SettingsNavigationRow(
                        icon = Icons.Default.Wifi,
                        iconBg = Color(0xFF34C759),
                        title = "Home_5G_HighSpeed",
                        subtitle = "Connected",
                        onClick = {}
                    )
                    HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                    SettingsNavigationRow(
                        icon = Icons.Default.Lock,
                        iconBg = Color.Gray,
                        title = "Apple_Guest_Network",
                        subtitle = "Saved",
                        onClick = {}
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsBluetoothView(prefs: LauncherPreferences) {
    var btOn by remember { mutableStateOf(prefs.bluetoothEnabled) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
            shape = RoundedCornerShape(14.dp)
        ) {
            SettingsSwitchRow(
                icon = Icons.Default.Bluetooth,
                iconBg = Color(0xFF007AFF),
                title = "Bluetooth",
                checked = btOn,
                onCheckedChange = {
                    btOn = it
                    prefs.bluetoothEnabled = it
                    try {
                        val intent = Intent(Settings.ACTION_BLUETOOTH_SETTINGS)
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        context.startActivity(intent)
                    } catch (e: Exception) {}
                }
            )
        }

        if (btOn) {
            Text(
                text = "MY DEVICES",
                color = Color.Gray,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column {
                    SettingsNavigationRow(
                        icon = Icons.Default.Headphones,
                        iconBg = Color(0xFF8E8E93),
                        title = "AirPods Pro 2",
                        subtitle = "Connected",
                        onClick = {}
                    )
                    HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                    SettingsNavigationRow(
                        icon = Icons.Default.Watch,
                        iconBg = Color(0xFF8E8E93),
                        title = "Apple Watch Ultra 2",
                        subtitle = "Connected",
                        onClick = {}
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsDisplayView(prefs: LauncherPreferences) {
    var darkOn by remember { mutableStateOf(prefs.isDarkMode) }
    var dynamicIsland by remember { mutableStateOf(prefs.showDynamicIsland) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column {
                SettingsSwitchRow(
                    icon = Icons.Default.DarkMode,
                    iconBg = Color(0xFF5856D6),
                    title = "Dark Appearance",
                    checked = darkOn,
                    onCheckedChange = {
                        darkOn = it
                        prefs.isDarkMode = it
                    }
                )
                HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                SettingsSwitchRow(
                    icon = Icons.Default.PanoramaHorizontalSelect,
                    iconBg = Color(0xFF007AFF),
                    title = "Dynamic Island Notch",
                    checked = dynamicIsland,
                    onCheckedChange = {
                        dynamicIsland = it
                        prefs.showDynamicIsland = it
                    }
                )
            }
        }
    }
}

@Composable
private fun SettingsWallpaperView(prefs: LauncherPreferences) {
    var selectedWallpaper by remember { mutableStateOf(prefs.wallpaperIndex) }

    val wallpapers = listOf(
        "iOS 27 Dynamic Ocean Blue",
        "iOS 27 Midnight Dark",
        "iOS 27 Purple Glass",
        "iOS 27 Sunset Gold",
        "iOS 27 Emerald Green"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "CHOOSE WALLPAPER",
            color = Color.Gray,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column {
                wallpapers.forEachIndexed { index, name ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedWallpaper = index
                                prefs.wallpaperIndex = index
                            }
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = name, color = Color.White, fontSize = 16.sp)
                        if (selectedWallpaper == index) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Selected",
                                tint = Color(0xFF007AFF)
                            )
                        }
                    }
                    if (index < wallpapers.size - 1) {
                        HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsBatteryView(prefs: LauncherPreferences) {
    var lowPower by remember { mutableStateOf(false) }
    var currentCycles by remember { mutableStateOf(prefs.chargeCycleCount) }
    val context = LocalContext.current

    // Register live battery charge cycle listener
    DisposableEffect(Unit) {
        val receiver = BatteryChargeReceiver { newCount ->
            currentCycles = newCount
        }
        val filter = IntentFilter(Intent.ACTION_POWER_CONNECTED)
        context.registerReceiver(receiver, filter)
        onDispose {
            try { context.unregisterReceiver(receiver) } catch (e: Exception) {}
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Low Power Mode Card
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
            shape = RoundedCornerShape(14.dp)
        ) {
            SettingsSwitchRow(
                icon = Icons.Default.BatterySaver,
                iconBg = Color(0xFFFFCC00),
                title = "Low Power Mode",
                checked = lowPower,
                onCheckedChange = { lowPower = it }
            )
        }

        Text(
            text = "BATTERY HEALTH & CHARGE CYCLES",
            color = Color.Gray,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 4.dp)
        )

        // Charge Cycles & Health Card (Pure English + Dynamic Counter)
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Maximum Capacity", color = Color.White, fontSize = 16.sp)
                    Text(
                        text = "100%",
                        color = Color(0xFF34C759),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFF2C2C2E), thickness = 0.5.dp)

                // Battery Charge Cycle Count (Live Dynamic Update on every Charge)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Cycle Count", color = Color.White, fontSize = 16.sp)
                        Text(text = "Increments every time charger connects", color = Color.Gray, fontSize = 11.sp)
                    }
                    Text(
                        text = "$currentCycles Cycles",
                        color = Color(0xFF007AFF),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFF2C2C2E), thickness = 0.5.dp)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Peak Performance Capability", color = Color.White, fontSize = 16.sp)
                    Text(
                        text = "Normal",
                        color = Color(0xFF34C759),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsGeneralView(onNavigate: (SettingsSubScreen) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column {
                SettingsNavigationRow(
                    icon = Icons.Default.Info,
                    iconBg = Color(0xFF8E8E93),
                    title = "About",
                    onClick = { onNavigate(SettingsSubScreen.ABOUT) }
                )
                HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.5.dp)
                SettingsNavigationRow(
                    icon = Icons.Default.SystemUpdate,
                    iconBg = Color(0xFF007AFF),
                    title = "Software Update",
                    subtitle = "iOS 27.0.0 Up to date",
                    onClick = {}
                )
            }
        }
    }
}

@Composable
private fun SettingsAppsView(apps: List<AppInfo>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(apps) { app ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = app.label, color = Color.White, fontSize = 16.sp)
                    Text(text = app.category.displayName, color = Color.Gray, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun SettingsNavigationRow(
    icon: ImageVector,
    iconBg: Color,
    title: String,
    subtitle: String = "",
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = title,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            if (subtitle.isNotEmpty()) {
                Text(
                    text = subtitle,
                    color = Color.Gray,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    icon: ImageVector,
    iconBg: Color,
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = title,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFF34C759),
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFF3A3A3C)
            )
        )
    }
}
