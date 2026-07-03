package com.testkmp.payattention

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PayAttentionGuideTest {
    @Test
    fun `h5 migration items should contain expected entries`() {
        val items = PayAttentionGuide.h5MigrationItems()

        assertEquals(4, items.size)
        assertTrue(items.all { it.tag == "pay-attention" })
        assertTrue(items.any { it.id == "kmp-interface-contract" })
    }
}
