package nl.maartenvisscher.aoc2026.day7

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.util.Scanner

class LavaFlowsTest {
    private val sampleArea = Area(
        Scanner(
            """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
            """.trimIndent()
        )
    )

    @Test
    fun coordinates() {
        val coordinates = LocationLinearSystem(sampleArea).coordinates("SHOVEL")
        assertEquals(10185, coordinates.x)
        assertEquals(13797, coordinates.y)
    }
}
