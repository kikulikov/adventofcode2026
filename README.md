# Advent of Code 2026

Kotlin solutions for [Advent of Code 2026](https://adventofcode.com/2026).

## Requirements

- JDK 25 (Gradle downloads it through the Foojay resolver if needed)

## Layout

```text
app/src/main/kotlin/org/example/
  Day.kt              # puzzle interface
  Input.kt            # loads app/src/main/resources/dayN.txt
  Runner.kt           # entry point and day registry
  days/Day01.kt       # one file per day
app/src/test/kotlin/org/example/days/
  Day01Test.kt        # sample-answer tests
```

## Add a day

1. Create `app/src/main/kotlin/org/example/days/DayNN.kt` implementing `Day`.
2. Implement `part1` and `part2`.
3. Register the day in `Runner.kt` (`NN to DayNN()`).
4. Put the sample input and expected answers in `DayNNTest.kt`.
   Parts may need different samples, as in `Day02Test`.

## Run

```bash
./gradlew run --args="1"     # both parts of day 1
./gradlew run --args="1 2"   # only part 2
./gradlew test               # sample tests
./gradlew ktlintCheck        # lint (runs as part of check)
./gradlew ktlintFormat       # auto-format
```

Real inputs are not committed. Save yours as `app/src/main/resources/dayN.txt`
(download from `https://adventofcode.com/2026/day/N/input`).
