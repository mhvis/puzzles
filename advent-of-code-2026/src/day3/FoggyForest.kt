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
     * Rotated squares are supported by supplying the offset from the top-left
     * coordinate.
     *
     * @param x top-left x-coordinate
     * @param y top-left y-coordinate
     * @param size width/height of the square
     * @param offset in case the square is rotated, the distance between the top-left coordinate and where the tree is
     */
    fun isSquare(x: Int, y: Int, size: Int, offset: Int = 0): Boolean {
        if (size < 2) {
            throw IllegalArgumentException("Invalid size")
        }
        if (offset + 1 >= size) {
            // If the offset+1 is equal to the size, the square is rotated 90 degrees
            throw IllegalArgumentException("Invalid offset")
        }

        val edge = size - 1  // To get to the next corner we need to travel a size-1 distance

        return isTree(x + offset, y)
                && isTree(x + edge, y + offset)
                && isTree(x, y + edge - offset)
                && isTree(x + edge - offset, y + edge)
    }

    fun countSquares(): Int {
        var count = 0
        for ((x, y) in coordinateIterator()) {
            for (size in 2..min(gridWidth - x, gridHeight - y)) {
                if (isSquare(x, y, size)) {
                    count++
                }
            }
        }
        return count
    }

    fun countSquaresWithRotations(): Int {
        var count = 0
        for ((x, y) in coordinateIterator()) {
            for (size in 2..min(gridWidth - x, gridHeight - y)) {
                for (offset in 0..size - 2) {
                    if (isSquare(x, y, size, offset)) {
                        count++
                    }
                }
            }
        }
        return count
    }

    fun coordinateIterator(): Iterator<Pair<Int, Int>> {
        return iterator {
            for (x in 0..<(gridWidth - 1)) {
                for (y in 0..<(gridHeight - 1)) {
                    yield(Pair(x, y))
                }
            }
        }
    }
}

fun main() {
    val forest = FoggyForest.createFromStdin()
    println("Without rotations: ${forest.countSquares()}")
    println("With rotations: ${forest.countSquaresWithRotations()}")
}
