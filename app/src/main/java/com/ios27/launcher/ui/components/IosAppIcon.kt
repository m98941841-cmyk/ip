package com.ios27.launcher.ui.components

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ios27.launcher.data.AppInfo
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun IosAppIcon(
    app: AppInfo,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 60.dp,
    showLabel: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(4.dp)
    ) {
        Box(contentAlignment = Alignment.TopEnd) {
            // Icon squircle surface
            Box(
                modifier = Modifier
                    .size(iconSize)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(iconSize * 0.23f),
                        clip = false
                    )
                    .clip(RoundedCornerShape(iconSize * 0.23f))
                    .background(
                        if (app.isIosBuiltIn) {
                            Brush.verticalGradient(
                                colors = listOf(
                                    app.iosIconBgColor.copy(alpha = 0.95f),
                                    app.iosIconBgColor.copy(alpha = 0.80f)
                                )
                            )
                        } else {
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF2C2C2E),
                                    Color(0xFF1C1C1E)
                                )
                            )
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                when {
                    // Custom live date for Calendar app
                    app.label.equals("Calendar", ignoreCase = true) || app.id == "ios_calendar" -> {
                        CalendarLiveIcon(iconSize)
                    }
                    // Vector icon for iOS built-ins
                    app.vectorIcon != null -> {
                        Icon(
                            painter = rememberVectorPainter(app.vectorIcon),
                            contentDescription = app.label,
                            tint = Color.White,
                            modifier = Modifier.size(iconSize * 0.55f)
                        )
                    }
                    // System app drawable
                    app.icon != null -> {
                        val painter = remember(app.icon) { drawableToPainter(app.icon) }
                        Image(
                            painter = painter,
                            contentDescription = app.label,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(iconSize * 0.23f))
                        )
                    }
                    // Fallback letter icon
                    else -> {
                        Text(
                            text = app.label.take(1).uppercase(),
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Notification Badge
            if (app.badgeCount > 0) {
                Box(
                    modifier = Modifier
                        .offset(x = 6.dp, y = (-4).dp)
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFF3B30)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (app.badgeCount > 99) "99+" else app.badgeCount.toString(),
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        if (showLabel) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = app.label,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CalendarLiveIcon(size: Dp) {
    val dayName = remember { SimpleDateFormat("EEE", Locale.ENGLISH).format(Date()).uppercase() }
    val dayNum = remember { SimpleDateFormat("d", Locale.ENGLISH).format(Date()) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Text(
            text = dayName,
            color = Color(0xFFFF3B30),
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = dayNum,
            color = Color.Black,
            fontSize = 22.sp,
            fontWeight = FontWeight.Light
        )
    }
}

private fun drawableToPainter(drawable: Drawable): Painter {
    return try {
        if (drawable is BitmapDrawable && drawable.bitmap != null) {
            BitmapPainter(drawable.bitmap.asImageBitmap())
        } else {
            val bitmap = Bitmap.createBitmap(
                drawable.intrinsicWidth.coerceAtLeast(100),
                drawable.intrinsicHeight.coerceAtLeast(100),
                Bitmap.Config.ARGB_8888
            )
            val canvas = Canvas(bitmap)
            drawable.setBounds(0, 0, canvas.width, canvas.height)
            drawable.draw(canvas)
            BitmapPainter(bitmap.asImageBitmap())
        }
    } catch (e: Exception) {
        ColorPainter(Color.Gray)
    }
}
