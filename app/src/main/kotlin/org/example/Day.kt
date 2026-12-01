package org.example

/**
 * One Advent of Code puzzle.
 *
 * Keep each part self-contained: do not share mutable state between [part1] and [part2],
 * because both can run in the same process.
 */
interface Day {
    /** Sample input from the puzzle page, used by the tests. */
    val sample: String

    fun part1(input: List<String>): Any

    fun part2(input: List<String>): Any
}
