package org.example.days

import kotlin.test.Test
import kotlin.test.assertEquals
import org.junit.jupiter.api.Disabled

class Day01Test {

    private val day = Day01()

    @Test
    fun `part 1 sample`() {
        assertEquals("186276", day.part1(day.sample.lines()).toString())
    }

    @Test
    fun `part 2 sample`() {
        assertEquals("193050", day.part2(day.sample.lines()).toString())
    }
}
