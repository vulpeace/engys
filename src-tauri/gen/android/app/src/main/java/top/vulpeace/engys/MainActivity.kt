package top.vulpeace.engys

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import dev.mihomo.vpn.MihomoVpnService

class MainActivity : TauriActivity() {
  private var requestedRestore = false

  override fun onCreate(savedInstanceState: Bundle?) {
    enableEdgeToEdge()
    super.onCreate(savedInstanceState)
  }

  override fun onStart() {
    super.onStart()
    if (requestedRestore) return
    requestedRestore = true
    // Only the VPN process reads its preferences. It promotes itself if needed.
    try {
      startService(Intent(this, MihomoVpnService::class.java).setAction(MihomoVpnService.RESTORE))
    } catch (error: IllegalStateException) {
      android.util.Log.w("MihomoVpn", "Could not request service restoration", error)
    }
  }
}
