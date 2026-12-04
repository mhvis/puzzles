package day3

import nl.maartenvisscher.aoc2026.day3.FoggyForest
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class FoggyForestTest {
    val small1 = FoggyForest.createFromString(
        """
        #...#
        .....
        .....
        .....
        #...#
        """.trimIndent()
    )

    val small2 = FoggyForest.createFromString(
        """
        #####
        #####
        #####
        #####
        #####
        """.trimIndent()
    )

    val small3 = FoggyForest.createFromString(
        """
        .#...
        ....#
        .....
        #....
        ...#.
        """.trimIndent()
    )

    val small4 = FoggyForest.createFromString(
        """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
        """.trimIndent()
    )

    @Test
    fun gridDimensions() {
        assertEquals(5, small1.gridWidth)
        assertEquals(5, small1.gridHeight)
    }

    @Test
    fun isSquare() {
        assertTrue(small1.isSquare(0, 0, 5))
        assertFalse(small1.isSquare(0, 0, 4))
        assertFalse(small1.isSquare(0, 0, 6))
    }

    @Test
    fun countSquares() {
        assertEquals(1, small1.countSquares())
        assertEquals(30, small2.countSquares())
    }

    @Test
    fun countSquaresWithRotations() {
        assertEquals(1, small3.countSquaresWithRotations())
        assertEquals(196, small4.countSquaresWithRotations())
    }
}
