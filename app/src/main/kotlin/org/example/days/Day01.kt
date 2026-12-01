package org.example.days

import org.example.Day

/**
 * [--- Day 1 ---](https://adventofcode.com/2026/day/1)
 */
class Day01 : Day {

    // Paste the sample input from the puzzle page here.
    override val sample = """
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

    override fun part1(input: List<String>): Any {
        val table = input.groupingBy { it }.eachCount()

        return table.entries
            .sortedByDescending { it.value }
            .take(3)
            .fold(1) { acc, entry -> acc * entry.key.toInt() }
    }

    override fun part2(input: List<String>): Any {
        val table = input.groupingBy { it }.eachCount()

        return table.entries
            .sortedByDescending { it.value }
            .takeLast(3)
            .fold(1) { acc, entry -> acc * entry.key.toInt() }
    }
}
