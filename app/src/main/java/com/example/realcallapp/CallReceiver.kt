package com.example.realcallapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager

object CallTimer {
    var isCallActive = false
    var startTime: Long = 0
}

class CallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)

        when (state) {

            TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                // Call started
                CallTimer.isCallActive = true
                CallTimer.startTime = System.currentTimeMillis()
            }

            TelephonyManager.EXTRA_STATE_IDLE -> {
                // Call ended
                CallTimer.isCallActive = false
            }
        }
    }
}