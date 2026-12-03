package org.example

/**
 * Loads the real puzzle input for [day] from the classpath.
 *
 * Real inputs are not committed. Save yours as `app/src/main/resources/dayN.txt`
 * (download from `https://adventofcode.com/2026/day/N/input`).
 */
fun readInput(day: Int): List<String> {
    val name = "day$day.txt"
    val stream =
        Day::class.java.getResourceAsStream("/$name")
            ?: error(
                "Missing input for day $day. Save it as app/src/main/resources/$name " +
                    "(download: https://adventofcode.com/2026/day/$day/input).",
            )
    return stream.bufferedReader().use { it.readLines() }
}
