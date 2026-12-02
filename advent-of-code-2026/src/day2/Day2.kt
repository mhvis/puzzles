package nl.maartenvisscher.aoc2026.day2

private const val PATTERN = "roygbv"

/**
 * Computes the distance going from current waypoint to the next.
 */
fun distance(current: Char, next: Char): Int {
    val result = (PATTERN.indexOf(next) - PATTERN.indexOf(current) + PATTERN.length) % PATTERN.length
    if (result == 0) {
        return PATTERN.length
    }
    return result
}

class Day2(val program: String) {
    fun traveledDistanceFromRed(): Int {
        var position = 'r'
        var traveled = 0
        for (instruction in program) {
            traveled += distance(position, instruction)
            position = instruction
        }
        return traveled
    }

    /**
     * Rearranges the instructions in the program to maximize the distance traveled.
     */
    fun rearrangeToMaximizeDistance(): String {
        var result = ""
        for (i in PATTERN.indices) {
            val char = PATTERN[(-i + PATTERN.length) % PATTERN.length]
            val count = program.count { it == char }
            result += char.toString().repeat(count)
        }
        return result
    }
}

fun main() {
    val day2 = Day2(readln())
    println("Distance: ${day2.traveledDistanceFromRed()}")
    println("Maximized distance: ${Day2(day2.rearrangeToMaximizeDistance()).traveledDistanceFromRed()}")
}
