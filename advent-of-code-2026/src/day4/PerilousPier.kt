package nl.maartenvisscher.aoc2026.day4

fun main() {
    val lines = generateSequence { readlnOrNull() }.toList()
    println("Part One: ${lines.sumOf { Barcode(it).minimumSequence() }}")
    println("Part Two: ${Barcode(lines.joinToString("")).minimumSequence()}")
}
