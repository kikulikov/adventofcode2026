package org.example.days

import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {
    private val day = Day01()

    private val sample =
        """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
        """.trimIndent()

    @Test
    fun `part 1 sample`() {
        assertEquals("186276", day.part1(sample.lines()).toString())
    }

    @Test
    fun `part 2 sample`() {
        assertEquals("193050", day.part2(sample.lines()).toString())
    }
}
