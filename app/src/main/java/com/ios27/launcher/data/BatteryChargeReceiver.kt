package com.ios27.launcher.data

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BatteryChargeReceiver(private val onCycleCountIncremented: ((Int) -> Unit)? = null) : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        if (action == Intent.ACTION_POWER_CONNECTED) {
            val prefs = LauncherPreferences(context)
            prefs.chargeCycleCount += 1
            onCycleCountIncremented?.invoke(prefs.chargeCycleCount)
        }
    }
}
