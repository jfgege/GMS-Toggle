package com.jifeng.gmstoggle

import android.content.Context
import android.content.pm.PackageManager

/** Read-only GMS status. The actual switch is controlled by Xiaomi's own GMS settings page. */
object GmsController {
    const val GMS_PACKAGE = "com.google.android.gms"
    const val SECURITY_CENTER_PACKAGE = "com.miui.securitycenter"
    const val GMS_SETTINGS_ACTIVITY = "com.miui.googlebase.ui.GmsCoreSettings"

    fun isInstalled(context: Context): Boolean {
        return try {
            context.packageManager.getApplicationInfo(GMS_PACKAGE, 0)
            true
        } catch (e: PackageManager.NameNotFoundException) {
            false
        }
    }

    fun isEnabled(context: Context): Boolean {
        return try {
            val state = context.packageManager.getApplicationEnabledSetting(GMS_PACKAGE)
            state != PackageManager.COMPONENT_ENABLED_STATE_DISABLED &&
                state != PackageManager.COMPONENT_ENABLED_STATE_DISABLED_USER &&
                state != PackageManager.COMPONENT_ENABLED_STATE_DISABLED_UNTIL_USED
        } catch (e: Throwable) {
            try {
                context.packageManager.getApplicationInfo(GMS_PACKAGE, 0).enabled
            } catch (ignored: Throwable) {
                false
            }
        }
    }
}
