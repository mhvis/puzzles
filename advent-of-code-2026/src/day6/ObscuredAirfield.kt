package nl.maartenvisscher.aoc2026.day6

fun main() {
    val grid = Grid.createFromStdin()
    println(grid.findMiddle().id)
}
