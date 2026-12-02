package nl.maartenvisscher.aoc2026.day1

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val parts = HashMap<Int, Int>()

    while (scanner.hasNextInt()) {
        parts.compute(scanner.nextInt(), { _, v -> v?.plus(1) ?: 1 })
    }

    val max = mutableListOf<Int?>(null, null, null)
    val min = mutableListOf<Int?>(null, null, null)

    for ((part, count) in parts) {
        for (i in max.indices) {
            if (max[i] == null || count > parts.getValue(max[i]!!)) {
                if (i > 0) {
                    max[i - 1] = max[i]
                }
                max[i] = part
            }
        }
        for (i in min.indices) {
            if (min[i] == null || count < parts.getValue(min[i]!!)) {
                if (i > 0) {
                    min[i - 1] = min[i]
                }
                min[i] = part
            }
        }
    }

    println("Max: ${max.reduce { acc, i -> acc!! * i!! }}")
    println("Min: ${min.reduce { acc, i -> acc!! * i!! }}")
}
