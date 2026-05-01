package com.hadiyarajesh.composetemplate

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.util.Log
import android.view.KeyEvent
import android.view.accessibility.AccessibilityEvent

class ButtonService : AccessibilityService() {

    // Required by Android, but we don't need to use them for this
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}

    // THIS is where the magic happens
    override fun onKeyEvent(event: KeyEvent): Boolean {
        // Listen specifically for our custom '0' button being pressed down
        if (event.keyCode == 0 && event.action == KeyEvent.ACTION_DOWN) {
            
            // Log.d("ButtonTracker", "Essential Button Pressed! Launching App...")
            
            // 1. Find our app's main launcher screen
            val launchIntent = packageManager.getLaunchIntentForPackage(packageName)
            
            if (launchIntent != null) {
                // 2. Background services don't have screens, so we MUST tell Android 
                // to open this as a brand new visual task
                launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                
                // 3. Fire it!
                startActivity(launchIntent)
            }
            
            // Return true to tell Android "I handled this button, don't do anything else with it"
            return true 
        }
        
        // For all other normal buttons (volume, power), let them act normally
        return super.onKeyEvent(event)
    }
}