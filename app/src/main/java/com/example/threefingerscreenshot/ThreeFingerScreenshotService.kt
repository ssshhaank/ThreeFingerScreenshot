package com.example.threefingerscreenshot

import android.accessibilityservice.AccessibilityGestureEvent
import android.accessibilityservice.AccessibilityService
import android.app.KeyguardManager
import android.content.Context
import android.view.accessibility.AccessibilityEvent

class ThreeFingerScreenshotService : AccessibilityService() {

    override fun onGesture(gestureEvent: AccessibilityGestureEvent): Boolean {
        if (gestureEvent.gestureId == GESTURE_3_FINGER_SWIPE_DOWN) {
            val keyguardManager = getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager
            val prefs = getSharedPreferences("prefs", Context.MODE_PRIVATE)
            val allowOnLockScreen = prefs.getBoolean("allow_on_lock_screen", false)

            if (keyguardManager.isKeyguardLocked && !allowOnLockScreen) {
                return false
            }

            performGlobalAction(GLOBAL_ACTION_TAKE_SCREENSHOT)
            return true
        }
        return super.onGesture(gestureEvent)
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}

    override fun onInterrupt() {}
}