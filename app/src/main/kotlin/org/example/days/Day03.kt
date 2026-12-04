package org.example.days

import org.example.Day

/**
 * [--- Day 3 ---](https://adventofcode.com/2026/day/3)
 */
class Day03 : Day {
    // #.#.#
    // .....
    // #.#.#
    // .....
    // #.#.#
    override fun part1(input: List<String>): Any {
        val grid = input.map { it.toCharArray() }.toTypedArray() // grid[r][c] = 'X' now allowed
        val rows = grid.size
        val cols = grid[0].size
        val trees = HashSet<Pair<Int, Int>>()

        for (r in 0 until rows) {
            for (c in 0 until cols) {
                if (grid[r][c] == '#') {
                    trees.add(Pair(r, c))
                }
            }
        }

        var count = 0

        for (c in trees) {
            for (d in trees) {
                if (d.first <= c.first || d.second <= c.second) {
                    continue
                }

                if (d.first - c.first == d.second - c.second &&
                    trees.contains(Pair(c.first, d.second)) &&
                    trees.contains(Pair(d.first, c.second))
                ) {
                    count += 1
                }
            }
        }

        return count
    }

    override fun part2(input: List<String>): Any {
        val trees = HashSet<Pair<Int, Int>>()

        for (r in input.indices) {
            for (c in input[r].indices) {
                if (input[r][c] == '#') {
                    trees.add(Pair(r, c))
                }
            }
        }

        var count = 0L

        for (a in trees) {
            for (b in trees) {
                if (a == b) {
                    continue
                }

                val dr = b.first - a.first
                val dc = b.second - a.second

                // Rotate the edge a -> b by 90 degrees: (dr, dc) -> (-dc, dr).
                val c = Pair(b.first - dc, b.second + dr)
                val d = Pair(a.first - dc, a.second + dr)

                if (trees.contains(c) && trees.contains(d)) {
                    count += 1
                }
            }
        }

        // Each square is found once from each of its four sides.
        return count / 4
    }
}
