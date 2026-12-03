package org.example.days

import kotlin.test.Test
import kotlin.test.assertEquals
import org.junit.jupiter.api.Disabled

class Day02Test {

    private val day = Day02()

    @Test
    fun `part 1 sample`() {
        assertEquals("16", day.part1(day.sample.lines()).toString())
    }

    @Test
    fun `part 2 sample`() {
        assertEquals("32", day.part2("rybryb".lines()).toString())
    }
}
