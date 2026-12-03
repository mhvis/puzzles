package nl.maartenvisscher.aoc2026.day3

import kotlin.math.min

class FoggyForest(val forest: List<String>) {
    val gridWidth
        get() = forest[0].length
    val gridHeight
        get() = forest.size

    companion object {
        fun createFromStdin(): FoggyForest {
            return FoggyForest(generateSequence(::readlnOrNull).toList())
        }

        fun createFromString(s: String): FoggyForest {
            return FoggyForest(s.lines().map(String::trim).filter(String::isNotBlank))
        }
    }

    /**
     * Returns true when the given position has a tree.
     *
     * Returns false when the position is outside the grid.
     */
    fun isTree(x: Int, y: Int): Boolean {
        if (x !in 0..<gridWidth || y !in 0..<gridHeight) {
            return false
        }
        return forest[y][x] == '#'
    }

    /**
     * Returns true when the corners of the given square are all trees.
     *
     * @param x top-left x-coordinate
     * @param y top-left y-coordinate
     * @param size width/height of the square
     */
    fun isSquare(x: Int, y: Int, size: Int): Boolean {
        if (size < 2) {
            throw IllegalArgumentException("Invalid size")
        }

        return isTree(x, y) && isTree(x + size - 1, y) && isTree(x, y + size - 1) && isTree(x + size - 1, y + size - 1)
    }

    fun countSquares(): Int {
        var count = 0
        for (x in 0..<(gridWidth - 1)) {
            for (y in 0..<(gridHeight - 1)) {
                for (size in 2..min(gridWidth - x, gridHeight - y)) {
                    if (isSquare(x, y, size)) {
                        count++
                    }
                }
            }
        }
        return count
    }
}

fun main() {
    println(FoggyForest.createFromStdin().countSquares())
}
