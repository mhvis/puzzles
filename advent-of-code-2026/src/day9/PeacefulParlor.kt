package nl.maartenvisscher.aoc2026.day9

import java.math.BigInteger

/**
 * Represents (x,y) coordinates or deltas.
 */
data class Vector(val x: Int, val y: Int) {
    operator fun plus(other: Vector) = Vector(x + other.x, y + other.y)
}

enum class Direction {
    TOP, RIGHT, BOTTOM, LEFT;

    fun delta() = when (this) {
        TOP -> Vector(0, -1)
        RIGHT -> Vector(1, 0)
        BOTTOM -> Vector(0, 1)
        LEFT -> Vector(-1, 0)
    }

    /**
     * Returns the opposite direction.
     */
    operator fun not() = when (this) {
        TOP -> BOTTOM
        RIGHT -> LEFT
        BOTTOM -> TOP
        LEFT -> RIGHT
    }

    /**
     * Returns the trace types that connect in this direction.
     */
    fun traces(): List<Char> = when (this) {
        TOP -> listOf('|', 'L', 'J')
        RIGHT -> listOf('-', 'F', 'L')
        BOTTOM -> listOf('|', 'F', '7')
        LEFT -> listOf('-', '7', 'J')
    }
}

enum class Trace(val trace: Char) {
    TB('|'), RL('-'), RB('F'), BL('7'), TR('L'), TL('J');

    fun directions() = when (this) {
        TB -> Pair(Direction.TOP, Direction.BOTTOM)
        RL -> Pair(Direction.RIGHT, Direction.LEFT)
        RB -> Pair(Direction.RIGHT, Direction.BOTTOM)
        BL -> Pair(Direction.BOTTOM, Direction.LEFT)
        TR -> Pair(Direction.TOP, Direction.RIGHT)
        TL -> Pair(Direction.TOP, Direction.LEFT)
    }

    companion object {
        fun of(c: Char): Trace {
            for (t in entries) {
                if (t.trace == c) {
                    return t
                }
            }
            throw IllegalArgumentException("Invalid character")
        }
    }
}

fun basePrintTime(c: Char): Int = when (c) {
    '|' -> 2
    '-' -> 3
    'F' -> 5
    '7' -> 7
    'L' -> 11
    'J' -> 13
    else -> throw IllegalArgumentException("Invalid trace")
}

fun positionFactor(x: Int, y: Int): BigInteger =
    BigInteger.ONE + y.toBigInteger() + x.toBigInteger() * 1000.toBigInteger()

class Board {
    private val board: Array<CharArray>
    private val obstructions: Int

    constructor(input: String) {
        board = input
            .splitToSequence("\n")
            .filter(String::isNotEmpty)
            .map(String::toCharArray)
            .toList()
            .toTypedArray()
        obstructions = board.sumOf { r -> r.count { c -> c == '#' } }
    }

    /**
     * Reads from standard input.
     */
    constructor() : this(
        generateSequence(::readlnOrNull).joinToString("\n")
    )

    fun width() = board[0].size
    fun height() = board.size
    fun inside(v: Vector) = v.x >= 0 && v.y >= 0 && v.x < width() && v.y < height()
    fun tile(v: Vector) = board[v.y][v.x]

    /**
     * Returns whether the board tile connects in given direction.
     *
     * Returns null when it's not known because the tile is damaged.
     */
    fun connects(v: Vector, d: Direction): Boolean? {
        if (!inside(v)) {
            return false
        }
        return when (tile(v)) {
            '.' -> null
            '#' -> false
            in d.traces() -> true
            else -> false
        }
    }

    fun printTime(): BigInteger {
        var sum = BigInteger.ZERO
        for (y in board.indices) {
            for (x in board[y].indices) {
                if (board[y][x] != '.' && board[y][x] != '#') {
                    sum += basePrintTime(board[y][x]).toBigInteger() * positionFactor(x, y)
                }

            }
        }
        return sum
    }

    override fun toString(): String {
        return board.joinToString("\n") { c -> c.joinToString("") }
    }

    /**
     * Constructs all traces that fit at the given tile.
     */
    fun traceCandidates(v: Vector): List<Char> {
        var candidates = listOf('|', '-', 'F', '7', 'L', 'J').asSequence()

        for (d in Direction.entries) {
            val connects = connects(v + d.delta(), !d)
            if (connects == true) {
                candidates = candidates.filter { c -> c in d.traces() }
            }
            if (connects == false) {
                candidates = candidates.filter { c -> c !in d.traces() }
            }
        }

        return candidates.toList()
    }

    private fun findIncompleteCycle(v: Vector, d: Direction, initial: Vector = v, length: Int = 1): Boolean {
        if (length > 1 && v == initial) {
            // The cycle length must be strictly less than the total number of available tiles,
            // because otherwise the cycle is complete.
            return length < width() * height() - obstructions
        }

        val damaged = tile(v) == '.'

        if (damaged) {
            val candidates = traceCandidates(v)
            if (candidates.size != 1) {
                return false
            }
            board[v.y][v.x] = candidates.first()
        }

        val directions = Trace.of(tile(v)).directions()
        val other = if (directions.first == d) directions.second else directions.first
        val result = findIncompleteCycle(v + other.delta(), !other, initial, length + 1)

        if (damaged) {
            board[v.y][v.x] = '.'
        }
        return result
    }

    fun fillTile(v: Vector, complete: Boolean = false): Boolean {
        val candidates = traceCandidates(v)
        if (candidates.size == 1) {
            board[v.y][v.x] = candidates[0] // Only one trace fits
            return true
        } else if (complete) {
            // Try all candidates and exclude those that create a cycle
            val filtered = candidates.filter { c ->
                board[v.y][v.x] = c
                val result = !findIncompleteCycle(v, Trace.of(c).directions().first)
                board[v.y][v.x] = '.'
                result
            }
            if (filtered.size == 1) {
                board[v.y][v.x] = filtered.first()
                return true
            }
        }
        return false
    }

    fun fillBoard(complete: Boolean = false): Board {
        // Poor man's resetting for loop
        var y = 0
        while (y < board.size) {
            var x = 0
            while (x < board[y].size) {
                val v = Vector(x, y)
                if (tile(v) == '.') {
                    if (fillTile(v, complete)) {
                        x = 0 // A tile was filled, start over from the beginning
                        y = 0
                    }
                }
                x++
            }
            y++
        }
        return this
    }
}

fun main() {
    val board = Board()
    println(board.fillBoard(false).printTime())
    println(board.fillBoard(true).printTime())
}
