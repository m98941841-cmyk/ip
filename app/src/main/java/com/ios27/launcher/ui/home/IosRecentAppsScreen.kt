package com.ios27.launcher.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ios27.launcher.data.AppInfo
import com.ios27.launcher.ui.components.IosAppIcon

@Composable
fun IosRecentAppsScreen(
    visible: Boolean,
    apps: List<AppInfo>,
    onAppClick: (AppInfo) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val recentList = remember { mutableStateListOf<AppInfo>() }

    LaunchedEffect(visible) {
        if (visible) {
            recentList.clear()
            recentList.addAll(apps.take(6))
        }
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(initialScale = 0.85f),
        exit = fadeOut() + scaleOut(targetScale = 0.85f)
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.85f))
                .clickable { onDismiss() }
                .statusBarsPadding()
                .padding(vertical = 24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "App Switcher",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 16.dp)
                )

                if (recentList.isEmpty()) {
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No Recent Apps",
                            color = Color.Gray,
                            fontSize = 16.sp
                        )
                    }
                } else {
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(420.dp),
                        contentPadding = PaddingValues(horizontal = 40.dp),
                        horizontalArrangement = Arrangement.spacedBy(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        itemsIndexed(recentList) { _, app ->
                            var isDismissing by remember { mutableStateOf(false) }

                            if (!isDismissing) {
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                                    shape = RoundedCornerShape(24.dp),
                                    modifier = Modifier
                                        .width(220.dp)
                                        .fillMaxHeight()
                                        .shadow(12.dp, RoundedCornerShape(24.dp))
                                        .pointerInput(Unit) {
                                            detectVerticalDragGestures { _, dragAmount ->
                                                if (dragAmount < -60) {
                                                    // Swipe Up Card Gesture to Dismiss App
                                                    isDismissing = true
                                                    recentList.remove(app)
                                                }
                                            }
                                        }
                                        .clickable {
                                            onAppClick(app)
                                            onDismiss()
                                        }
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(16.dp),
                                        verticalArrangement = Arrangement.SpaceBetween,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                IosAppIcon(
                                                    app = app,
                                                    onClick = {},
                                                    iconSize = 32.dp,
                                                    showLabel = false
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Text(
                                                    text = app.label,
                                                    color = Color.White,
                                                    fontSize = 14.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    maxLines = 1
                                                )
                                            }

                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = "Dismiss",
                                                tint = Color.Gray,
                                                modifier = Modifier
                                                    .size(18.dp)
                                                    .clickable {
                                                        recentList.remove(app)
                                                    }
                                            )
                                        }

                                        // App Screen Preview Card Placeholder
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .weight(1f)
                                                .padding(vertical = 12.dp)
                                                .clip(RoundedCornerShape(16.dp))
                                                .background(Color(0xFF2C2C2E)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "Swipe up to close",
                                                color = Color.Gray,
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Bottom Home Bar Indicator
                Box(
                    modifier = Modifier
                        .width(135.dp)
                        .height(5.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(Color.White)
                        .clickable { onDismiss() }
                )
            }
        }
    }
}
