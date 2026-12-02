package day2

import nl.maartenvisscher.aoc2026.day2.Day2
import nl.maartenvisscher.aoc2026.day2.distance
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Day2Test {
    @Test
    fun testDistance() {
        assertEquals(1, distance('r', 'o'))
        assertEquals(6, distance('r', 'r'))
        assertEquals(3, distance('o', 'b'))
        assertEquals(5, distance('o', 'r'))
    }

    @Test
    fun testTravelledDistanceFromRedExamples() {
        assertEquals(16, Day2("obbvb").traveledDistanceFromRed())
        assertEquals(11, Day2("roygbv").traveledDistanceFromRed())
        assertEquals(30, Day2("vbgyor").traveledDistanceFromRed())
        assertEquals(35, Day2("vvvvvv").traveledDistanceFromRed())
    }

    @Test
    fun testRearrangeToMaximizeDistance() {
        assertEquals("rrbbyy", Day2("rybryb").rearrangeToMaximizeDistance())
        assertEquals("rvvvbg", Day2("vrvbvg").rearrangeToMaximizeDistance())
    }
}