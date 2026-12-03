package org.example.days

import org.example.Day

/**
 * [--- Day 2 ---](https://adventofcode.com/2026/day/2)
 */
class Day02 : Day {
    override fun part1(input: List<String>): Any {
        val waypoints = "roygbv".toCharArray()
        val commands = input.joinToString("").trim().toCharArray()

        return calculate(commands, waypoints)
    }

    private fun calculate(
        commands: CharArray,
        waypoints: CharArray,
    ): Int {
        var current = 0 // robot starts on red
        var total = 0

        for (c in commands) {
            val target = waypoints.indexOf(c)
            var d = (target - current + waypoints.size) % waypoints.size
            if (d == 0) d = waypoints.size // "next" same color = one full lap
            total += d
            current = target
        }
        return total
    }

    override fun part2(input: List<String>): Any {
        val waypoints = "roygbv".toCharArray()
        val commands = input.joinToString("").trim().toCharArray()

        val sorted =
            commands.sortedBy { c ->
                when (c) {
                    'r' -> -10
                    'v' -> -9
                    'b' -> -8
                    'g' -> -7
                    'y' -> -6
                    'o' -> -5
                    else -> 1
                }
            }

        return calculate(sorted.toCharArray(), waypoints)
    }
}
