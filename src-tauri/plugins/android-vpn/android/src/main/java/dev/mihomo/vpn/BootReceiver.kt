package dev.mihomo.vpn

import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.util.Log

internal fun shouldRestoreAtBoot(enabled: Boolean, running: Boolean, desired: Boolean) =
    enabled && desired && !running

/** Runs in :vpn so the saved state has a single process owner. */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return
        val restore = shouldRestoreAtBoot(
            enabled = enabled(context),
            running = RuntimeState.status.optBoolean("running"),
            desired = RuntimeState.desired(context)
        )
        if (!restore) return
        try {
            context.startForegroundService(
                Intent(context, MihomoVpnService::class.java).setAction(MihomoVpnService.RESTORE)
            )
        } catch (error: SecurityException) {
            Log.w("MihomoVpn", "VPN startup permission denied at boot", error)
        } catch (error: IllegalStateException) {
            Log.w("MihomoVpn", "Android blocked VPN startup at boot", error)
        }
    }

    companion object {
        // Android persists the component override. The manifest default is disabled.
        fun enabled(context: Context): Boolean =
            context.packageManager.getComponentEnabledSetting(ComponentName(context, BootReceiver::class.java)) ==
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED

        fun setEnabled(context: Context, enabled: Boolean) {
            context.packageManager.setComponentEnabledSetting(
                ComponentName(context, BootReceiver::class.java),
                if (enabled) PackageManager.COMPONENT_ENABLED_STATE_ENABLED else PackageManager.COMPONENT_ENABLED_STATE_DEFAULT,
                PackageManager.DONT_KILL_APP
            )
        }
    }
}
