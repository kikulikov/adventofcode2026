package org.example

/**
 * One Advent of Code puzzle.
 *
 * Keep each part self-contained: do not share mutable state between [part1] and [part2],
 * because both can run in the same process.
 *
 * Sample inputs belong in the tests, not here.
 */
interface Day {
    fun part1(input: List<String>): Any

    fun part2(input: List<String>): Any
}
