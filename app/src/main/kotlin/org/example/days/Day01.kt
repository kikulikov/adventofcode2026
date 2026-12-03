package org.example.days

import org.example.Day

/**
 * [--- Day 1 ---](https://adventofcode.com/2026/day/1)
 */
class Day01 : Day {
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
