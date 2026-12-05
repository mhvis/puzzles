package nl.maartenvisscher.leetcode.q1

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class SolutionTest {
    @Test
    fun twoSum() {
        assertArrayEquals(intArrayOf(0, 1), Solution().twoSum(intArrayOf(2, 7, 11, 15), 9))
        assertArrayEquals(intArrayOf(1, 2), Solution().twoSum(intArrayOf(3, 2, 4), 6))
    }
}
