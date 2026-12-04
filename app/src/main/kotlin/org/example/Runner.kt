package org.example

import org.example.days.Day01
import org.example.days.Day02
import org.example.days.Day03

/** Register every implemented day here. */
private val days: Map<Int, Day> =
    mapOf(
        1 to Day01(),
        2 to Day02(),
        3 to Day03(),
    )

fun main(args: Array<String>) {
    val day =
        args.getOrNull(0)?.toIntOrNull()
            ?: error("usage: ./gradlew run --args=\"<day> [1|2]\"")
    val part = args.getOrNull(1)?.toIntOrNull()
    require(part == null || part in 1..2) { "part must be 1 or 2" }

    val solver = days[day] ?: error("day $day is not registered in Runner.kt")
    val input = readInput(day)

    if (part == null || part == 1) println("part 1: ${solver.part1(input)}")
    if (part == null || part == 2) println("part 2: ${solver.part2(input)}")
}
