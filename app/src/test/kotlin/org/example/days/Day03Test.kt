package org.example.days

import kotlin.test.Test
import kotlin.test.assertEquals

class Day03Test {
    private val day = Day03()

    // Paste the part 1 sample from https://adventofcode.com/2026/day/3
    private val samplePart1 =
        """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
        """.trimIndent()

    // Paste the part 2 sample; it may differ from part 1.
    private val samplePart2 =
        """
        ....#..
        .......
        #......
        .......
        ......#
        .......
        ..#....
        """.trimIndent()

    @Test
    fun `part 1 sample`() {
        assertEquals("5", day.part1(samplePart1.lines()).toString())
    }

    @Test
    fun `part 2 sample`() {
        assertEquals("1", day.part2(samplePart2.lines()).toString())
    }
}
