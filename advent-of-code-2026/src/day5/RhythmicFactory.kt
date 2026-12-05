package nl.maartenvisscher.aoc2026.day5

fun main() {
    val microwave = Microwave.createFromString(readln())
    println(microwave.sumOfAtMostThreePresses())
    println(microwave.sumOfAtMostFourDigits())
}
