package com.ios27.launcher.ui.controlcenter

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ios27.launcher.data.LauncherPreferences

@Composable
fun ControlCenterOverlay(
    visible: Boolean,
    onDismiss: () -> Unit,
    prefs: LauncherPreferences,
    onLaunchApp: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var wifiState by remember { mutableStateOf(prefs.wifiEnabled) }
    var bluetoothState by remember { mutableStateOf(prefs.bluetoothEnabled) }
    var airplaneState by remember { mutableStateOf(prefs.airplaneMode) }
    var cellularState by remember { mutableStateOf(prefs.cellularData) }
    var flashlightState by remember { mutableStateOf(prefs.flashlightOn) }
    var dndState by remember { mutableStateOf(prefs.doNotDisturb) }
    var brightness by remember { mutableStateOf(prefs.brightnessLevel) }
    var volume by remember { mutableStateOf(prefs.volumeLevel) }
    var isPlaying by remember { mutableStateOf(false) }
    var lowPowerMode by remember { mutableStateOf(false) }
    var darkModeState by remember { mutableStateOf(prefs.isDarkMode) }
    var screenRecording by remember { mutableStateOf(false) }

    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut()
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.85f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss
                )
                .padding(top = 40.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(enabled = false) {},
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Top Handle
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .width(42.dp)
                        .height(5.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.4f))
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Control Center",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.White
                        )
                    }
                }

                // Grid Row 1: Connectivity & Media Pod
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Connectivity Pod
                    ControlCard(modifier = Modifier.weight(1f).height(155.dp)) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.SpaceAround
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                ControlCircleButton(
                                    icon = Icons.Default.AirplanemodeActive,
                                    active = airplaneState,
                                    activeColor = Color(0xFFFF9500),
                                    onClick = {
                                        airplaneState = !airplaneState
                                        prefs.airplaneMode = airplaneState
                                    }
                                )
                                ControlCircleButton(
                                    icon = Icons.Default.SignalCellularAlt,
                                    active = cellularState,
                                    activeColor = Color(0xFF34C759),
                                    onClick = {
                                        cellularState = !cellularState
                                        prefs.cellularData = cellularState
                                    }
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                ControlCircleButton(
                                    icon = Icons.Default.Wifi,
                                    active = wifiState,
                                    activeColor = Color(0xFF007AFF),
                                    onClick = {
                                        wifiState = !wifiState
                                        prefs.wifiEnabled = wifiState
                                    }
                                )
                                ControlCircleButton(
                                    icon = Icons.Default.Bluetooth,
                                    active = bluetoothState,
                                    activeColor = Color(0xFF007AFF),
                                    onClick = {
                                        bluetoothState = !bluetoothState
                                        prefs.bluetoothEnabled = bluetoothState
                                    }
                                )
                            }
                        }
                    }

                    // Media Player Pod
                    ControlCard(modifier = Modifier.weight(1f).height(155.dp)) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(10.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Now Playing",
                                color = Color.Gray,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "iOS 27 Ambient Track",
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(onClick = {}) {
                                    Icon(
                                        imageVector = Icons.Default.SkipPrevious,
                                        contentDescription = "Prev",
                                        tint = Color.White
                                    )
                                }
                                IconButton(onClick = { isPlaying = !isPlaying }) {
                                    Icon(
                                        imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                        contentDescription = "Play/Pause",
                                        tint = Color.White,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                                IconButton(onClick = {}) {
                                    Icon(
                                        imageVector = Icons.Default.SkipNext,
                                        contentDescription = "Next",
                                        tint = Color.White
                                    )
                                }
                            }
                        }
                    }
                }

                // Grid Row 2: Lock/Focus & Vertical Sliders
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ControlCard(modifier = Modifier.fillMaxWidth().height(68.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clickable { dndState = !dndState }
                                    .padding(horizontal = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.DoNotDisturb,
                                    contentDescription = "Focus",
                                    tint = if (dndState) Color(0xFF5856D6) else Color.White,
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "Focus",
                                        color = Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (dndState) "Do Not Disturb" else "Off",
                                        color = Color.Gray,
                                        fontSize = 10.sp
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ControlSquareButton(
                                icon = Icons.Default.ScreenRotation,
                                active = true,
                                label = "Lock",
                                onClick = {},
                                modifier = Modifier.weight(1f)
                            )
                            ControlSquareButton(
                                icon = Icons.Default.Cast,
                                active = false,
                                label = "AirPlay",
                                onClick = {},
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    // Brightness & Volume Sliders
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        ControlSliderVertical(
                            value = brightness,
                            onValueChange = {
                                brightness = it
                                prefs.brightnessLevel = it
                            },
                            icon = Icons.Default.WbSunny,
                            modifier = Modifier.weight(1f).height(150.dp)
                        )

                        ControlSliderVertical(
                            value = volume,
                            onValueChange = {
                                volume = it
                                prefs.volumeLevel = it
                            },
                            icon = Icons.AutoMirrored.Filled.VolumeUp,
                            modifier = Modifier.weight(1f).height(150.dp)
                        )
                    }
                }

                // Grid Row 3: All iOS Quick Feature Tiles including QR/Barcode Scanner
                Text(
                    text = "CONTROL MODULES",
                    color = Color.Gray,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 4.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // QR & Barcode Scanner Tile
                    ControlSquareButton(
                        icon = Icons.Default.QrCodeScanner,
                        active = true,
                        activeColor = Color(0xFF34C759),
                        label = "Scan QR",
                        onClick = { onLaunchApp("com.android.camera") },
                        modifier = Modifier.weight(1f)
                    )

                    // Flashlight
                    ControlSquareButton(
                        icon = Icons.Default.FlashlightOn,
                        active = flashlightState,
                        activeColor = Color(0xFFFFCC00),
                        label = "Torch",
                        onClick = {
                            flashlightState = !flashlightState
                            prefs.flashlightOn = flashlightState
                        },
                        modifier = Modifier.weight(1f)
                    )

                    // Calculator
                    ControlSquareButton(
                        icon = Icons.Default.Calculate,
                        active = false,
                        label = "Calc",
                        onClick = { onLaunchApp("com.google.android.calculator") },
                        modifier = Modifier.weight(1f)
                    )

                    // Camera
                    ControlSquareButton(
                        icon = Icons.Default.CameraAlt,
                        active = false,
                        label = "Camera",
                        onClick = { onLaunchApp("com.android.camera") },
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Low Power Mode
                    ControlSquareButton(
                        icon = Icons.Default.BatterySaver,
                        active = lowPowerMode,
                        activeColor = Color(0xFFFFCC00),
                        label = "Low Power",
                        onClick = { lowPowerMode = !lowPowerMode },
                        modifier = Modifier.weight(1f)
                    )

                    // Dark Mode Toggle
                    ControlSquareButton(
                        icon = Icons.Default.DarkMode,
                        active = darkModeState,
                        activeColor = Color(0xFF5856D6),
                        label = "Dark Mode",
                        onClick = {
                            darkModeState = !darkModeState
                            prefs.isDarkMode = darkModeState
                        },
                        modifier = Modifier.weight(1f)
                    )

                    // Screen Record
                    ControlSquareButton(
                        icon = Icons.Default.Videocam,
                        active = screenRecording,
                        activeColor = Color(0xFFFF3B30),
                        label = "Record",
                        onClick = { screenRecording = !screenRecording },
                        modifier = Modifier.weight(1f)
                    )

                    // Timer / Stopwatch
                    ControlSquareButton(
                        icon = Icons.Default.Timer,
                        active = false,
                        label = "Timer",
                        onClick = { onLaunchApp("com.google.android.deskclock") },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun ControlCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .shadow(6.dp, RoundedCornerShape(22.dp))
            .clip(RoundedCornerShape(22.dp))
            .background(Color(0xCC2C2C2E))
            .padding(8.dp)
    ) {
        content()
    }
}

@Composable
private fun ControlCircleButton(
    icon: ImageVector,
    active: Boolean,
    activeColor: Color = Color(0xFF007AFF),
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(if (active) activeColor else Color(0x66545458))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
private fun ControlSquareButton(
    icon: ImageVector,
    active: Boolean,
    activeColor: Color = Color(0xFF007AFF),
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(68.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(if (active) activeColor else Color(0xCC2C2C2E))
            .clickable(onClick = onClick)
            .padding(6.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun ControlSliderVertical(
    value: Float,
    onValueChange: (Float) -> Unit,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(Color(0xCC2C2C2E)),
        contentAlignment = Alignment.BottomCenter
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(value.coerceIn(0.15f, 1f))
                .background(Color.White)
        )

        Box(
            modifier = Modifier
                .padding(bottom = 14.dp)
                .size(30.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (value > 0.4f) Color.Black else Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
