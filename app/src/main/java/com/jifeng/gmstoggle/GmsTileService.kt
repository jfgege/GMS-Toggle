package com.jifeng.gmstoggle

import android.app.PendingIntent
import android.content.ComponentName
import android.content.Intent
import android.graphics.drawable.Icon
import android.os.Build
import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.widget.Toast

/**
 * HyperOS Quick Settings tile that opens Xiaomi's built-in GMS settings page.
 *
 * Component confirmed for the target HyperOS setup:
 * com.miui.securitycenter/com.miui.googlebase.ui.GmsCoreSettings
 */
class GmsTileService : TileService() {
    private val gmsSettings = ComponentName(
        GmsController.SECURITY_CENTER_PACKAGE,
        GmsController.GMS_SETTINGS_ACTIVITY
    )

    override fun onStartListening() {
        super.onStartListening()
        refresh()
    }

    override fun onClick() {
        super.onClick()
        openGmsSettings()
    }

    private fun refresh() {
        val tile = qsTile ?: return

        val installed = GmsController.isInstalled(this)
        tile.icon = Icon.createWithResource(this, R.drawable.ic_gms)
        tile.label = getString(R.string.tile_label)

        tile.state = if (!installed) {
            Tile.STATE_UNAVAILABLE
        } else {
            Tile.STATE_INACTIVE
        }
        tile.updateTile()
    }

    private fun openGmsSettings() {
        val intent = Intent().apply {
            component = gmsSettings
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        try {
            collapseTo(intent, 1001)
        } catch (e: Throwable) {
            // Fallback: open Android Settings if Xiaomi removes/renames the component.
            try {
                val fallback = Intent(Settings.ACTION_SETTINGS).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                collapseTo(fallback, 1002)
                Toast.makeText(this, "无法直接打开 GMS 页面，已打开系统设置", Toast.LENGTH_SHORT).show()
            } catch (ignored: Throwable) {
                Toast.makeText(this, "无法打开 GMS 设置页面", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun collapseTo(intent: Intent, requestCode: Int) {
        if (Build.VERSION.SDK_INT >= 34) {
            val pendingIntent = PendingIntent.getActivity(
                this,
                requestCode,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            startActivityAndCollapse(pendingIntent)
        } else {
            @Suppress("DEPRECATION")
            startActivityAndCollapse(intent)
        }
    }
}
