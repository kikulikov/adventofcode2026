package org.example.days

import kotlin.test.Test
import kotlin.test.assertEquals

class Day02Test {
    private val day = Day02()

    private val samplePart1 = "obbvb"
    private val samplePart2 = "rybryb"

    @Test
    fun `part 1 sample`() {
        assertEquals("16", day.part1(samplePart1.lines()).toString())
    }

    @Test
    fun `part 2 sample`() {
        assertEquals("32", day.part2(samplePart2.lines()).toString())
    }
}
