package com.ios27.launcher.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ios27.launcher.data.AppInfo

@Composable
fun IosHapticTouchMenu(
    targetApp: AppInfo?,
    onDismiss: () -> Unit,
    onEditHomeScreen: () -> Unit,
    onShareApp: (AppInfo) -> Unit,
    onAppInfo: (AppInfo) -> Unit,
    onRemoveApp: (AppInfo) -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = targetApp != null,
        enter = fadeIn() + scaleIn(initialScale = 0.8f),
        exit = fadeOut() + scaleOut(targetScale = 0.8f)
    ) {
        if (targetApp != null) {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.65f))
                    .clickable { onDismiss() },
                contentAlignment = Alignment.Center
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xEE2C2C2E)),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier
                        .width(260.dp)
                        .shadow(16.dp, RoundedCornerShape(22.dp))
                        .clickable(enabled = false) {}
                ) {
                    Column(modifier = Modifier.padding(vertical = 8.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IosAppIcon(
                                app = targetApp,
                                onClick = {},
                                iconSize = 40.dp,
                                showLabel = false
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = targetApp.label,
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        HorizontalDivider(color = Color(0xFF3A3A3C), thickness = 0.5.dp)

                        HapticMenuItem(
                            icon = Icons.Default.Edit,
                            label = "Edit Home Screen",
                            color = Color.White,
                            onClick = {
                                onEditHomeScreen()
                                onDismiss()
                            }
                        )

                        HorizontalDivider(color = Color(0xFF3A3A3C), thickness = 0.5.dp)

                        HapticMenuItem(
                            icon = Icons.Default.Share,
                            label = "Share App",
                            color = Color.White,
                            onClick = {
                                onShareApp(targetApp)
                                onDismiss()
                            }
                        )

                        HorizontalDivider(color = Color(0xFF3A3A3C), thickness = 0.5.dp)

                        HapticMenuItem(
                            icon = Icons.Default.Info,
                            label = "App Information",
                            color = Color.White,
                            onClick = {
                                onAppInfo(targetApp)
                                onDismiss()
                            }
                        )

                        HorizontalDivider(color = Color(0xFF3A3A3C), thickness = 0.5.dp)

                        HapticMenuItem(
                            icon = Icons.Default.Delete,
                            label = "Remove App",
                            color = Color(0xFFFF3B30),
                            onClick = {
                                onRemoveApp(targetApp)
                                onDismiss()
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HapticMenuItem(
    icon: ImageVector,
    label: String,
    color: Color,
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
        Text(text = label, color = color, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        Icon(imageVector = icon, contentDescription = label, tint = color, modifier = Modifier.size(18.dp))
    }
}
