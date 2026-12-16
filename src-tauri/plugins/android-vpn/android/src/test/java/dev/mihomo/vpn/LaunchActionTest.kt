package dev.mihomo.vpn

import org.junit.Assert.assertEquals
import org.junit.Test

class LaunchActionTest {
    @Test fun coldLaunchRestoresLastRunningCore() {
        assertEquals(LaunchAction.RESTORE, launchAction(foreground = false, running = false) { true })
    }

    @Test fun freshInstallOrDisconnectStaysStopped() {
        assertEquals(LaunchAction.STOP, launchAction(foreground = false, running = false) { false })
    }

    @Test fun reopeningDuringStartupLeavesConnectionAlone() {
        assertEquals(LaunchAction.KEEP, launchAction(foreground = true, running = false) { error("unexpected read") })
    }

    @Test fun reopeningWithLiveCorePreservesIt() {
        assertEquals(LaunchAction.KEEP, launchAction(foreground = true, running = true) { error("unexpected read") })
    }
}
