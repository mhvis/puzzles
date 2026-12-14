package day6

import nl.maartenvisscher.aoc2026.day6.Grid
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class GridTest {
    val grid = Grid.createFromString(
        """
        7-8
        6-9,8
        1-4,6
        5-7,6,2
        9-2,4
        3-1
        8-3
        """.trimIndent()
    )

    @Test
    fun findMiddle() {
        assertEquals(6, grid.findMiddle().id)
    }

    @Test
    fun partTwoExample() {
        grid.setOrientation(1, Pair(11, 20), 2, Pair(10, 22), 3, Pair(12, 20))
        val light7 = grid.getLightById(7)
        assertEquals(12, light7.x)
        assertEquals(22, light7.y)
    }
}
