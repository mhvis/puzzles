package nl.maartenvisscher.leetcode.q72

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class SolutionTest {
    @Test
    fun example1() {
        assertEquals(3, Solution().minDistance("horse", "ros"))
    }

    @Test
    fun example2() {
        assertEquals(5, Solution().minDistance("intention", "execution"))
    }
}
