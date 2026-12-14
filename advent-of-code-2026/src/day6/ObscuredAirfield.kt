package nl.maartenvisscher.aoc2026.day6

fun main() {
    val grid = Grid.createFromStdin()
    grid.setOrientation(1, Pair(47, 30), 2, Pair(29, 59), 3, Pair(56, 35))

    println(grid.findMiddle().id)
    val light2026 = grid.getLightById(2026)
    println("${light2026.x},${light2026.y}")
}
