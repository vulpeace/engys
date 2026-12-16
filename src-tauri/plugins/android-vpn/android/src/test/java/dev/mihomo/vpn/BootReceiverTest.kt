package dev.mihomo.vpn

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BootReceiverTest {
    @Test fun startupRequiresOptIn() {
        assertFalse(shouldRestoreAtBoot(enabled = false, running = false, desired = true))
    }

    @Test fun startupRespectsDisconnect() {
        assertFalse(shouldRestoreAtBoot(enabled = true, running = false, desired = false))
    }

    @Test fun startupRestoresRunningCore() {
        assertTrue(shouldRestoreAtBoot(enabled = true, running = false, desired = true))
    }

    @Test fun systemVpnMayHaveAlreadyStarted() {
        assertFalse(shouldRestoreAtBoot(enabled = true, running = true, desired = true))
    }
}
