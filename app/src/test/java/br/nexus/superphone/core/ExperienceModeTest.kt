package br.nexus.superphone.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExperienceModeTest {
    @Test fun everyModeHasValidIntensityAndOrbSettings() {
        for (mode in ExperienceMode.values()) {
            assertTrue("invalid intensity for ${mode.id}", mode.intensity in 0..100)
            assertTrue("invalid orb size for ${mode.id}", mode.orbSizeDp in 36..96)
            assertTrue("invalid opacity for ${mode.id}", mode.orbOpacity in 20..100)
        }
    }

    @Test fun unknownModeFallsBackToNatural() {
        assertEquals(ExperienceMode.NATURAL, ExperienceMode.fromId("unknown"))
        assertEquals(ExperienceMode.NATURAL, ExperienceMode.fromId(null))
    }

    @Test fun pocketMiniPcUsesExistingSupportedControls() {
        val mode = ExperienceMode.POCKET_PC
        assertEquals(Preset.CYAN, mode.preset)
        assertEquals(72, mode.intensity)
        assertTrue(mode.label.contains("POCKET MINI PC"))
    }
}
