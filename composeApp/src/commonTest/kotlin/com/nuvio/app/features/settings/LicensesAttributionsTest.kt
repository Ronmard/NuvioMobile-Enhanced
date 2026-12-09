package com.nuvio.app.features.settings

import com.nuvio.app.core.build.AetherEngineConfig
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue
import nuvio.composeapp.generated.resources.Res
import nuvio.composeapp.generated.resources.settings_licenses_attributions_aetherengine_body
import nuvio.composeapp.generated.resources.settings_licenses_attributions_aetherengine_license
import nuvio.composeapp.generated.resources.settings_licenses_attributions_aetherengine_title
import nuvio.composeapp.generated.resources.settings_licenses_attributions_aetherengine_title_versioned
import nuvio.composeapp.generated.resources.settings_licenses_attributions_exoplayer_title
import nuvio.composeapp.generated.resources.settings_licenses_attributions_mpvkit_title

class LicensesAttributionsTest {
    @Test
    fun iosPlaybackLicensesListVersionedAetherEngineAboveMpvKit() {
        val items = platformLicenseItems(ios = true, aetherEngineVersion = "7.79.1")

        assertEquals(2, items.size)
        val aether = items[0]
        assertEquals(Res.string.settings_licenses_attributions_aetherengine_title_versioned, aether.titleRes)
        assertEquals("7.79.1", aether.titleArg)
        assertEquals(Res.string.settings_licenses_attributions_aetherengine_body, aether.bodyRes)
        assertEquals(Res.string.settings_licenses_attributions_aetherengine_license, aether.licenseRes)
        assertEquals("https://github.com/superuser404notfound/AetherEngine", aether.link)

        val mpv = items[1]
        assertEquals(Res.string.settings_licenses_attributions_mpvkit_title, mpv.titleRes)
        assertNull(mpv.titleArg)
    }

    @Test
    fun iosPlaybackLicensesFallBackToUnversionedTitleWhenVersionBlank() {
        for (blankVersion in listOf("", "   ")) {
            val items = platformLicenseItems(ios = true, aetherEngineVersion = blankVersion)

            assertEquals(2, items.size)
            assertEquals(Res.string.settings_licenses_attributions_aetherengine_title, items[0].titleRes)
            assertNull(items[0].titleArg)
        }
    }

    @Test
    fun androidPlaybackLicensesRemainExoPlayerOnly() {
        val items = platformLicenseItems(ios = false, aetherEngineVersion = "7.79.1")

        assertEquals(1, items.size)
        assertEquals(Res.string.settings_licenses_attributions_exoplayer_title, items[0].titleRes)
        assertNull(items[0].titleArg)
    }

    @Test
    fun formatAetherEngineTitleTrimsVersionAndFallsBackWhenBlank() {
        assertEquals("AetherEngine 6.89.1", formatAetherEngineTitle(" 6.89.1 "))
        assertEquals("AetherEngine 72b0cec", formatAetherEngineTitle("72b0cec"))
        assertEquals("AetherEngine", formatAetherEngineTitle(""))
        assertEquals("AetherEngine", formatAetherEngineTitle("   "))
    }

    @Test
    fun generatedAetherEngineConfigReadsResolvedVersionFromPackageResolved() {
        val version = AetherEngineConfig.VERSION
        assertTrue(
            version.isNotBlank(),
            "Expected AetherEngineConfig.VERSION to be populated from Package.resolved",
        )
        assertTrue(
            Regex("""^\d+\.\d+\.\d+.*|^[0-9a-f]{7}$""").matches(version),
            "Unexpected AetherEngineConfig.VERSION format: '$version'",
        )
    }
}
