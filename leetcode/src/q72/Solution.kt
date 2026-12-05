package nl.maartenvisscher.leetcode.q72

class Solution {
    lateinit var word1: String
    lateinit var word2: String
    lateinit var memo: Array<Array<Int?>>

    /**
     * Edit distance solution using dynamic programming.
     *
     * Based on Halim, Halim Competitive Programming 3, Chapter 6.5.1.
     */
    fun minDistance(word1: String, word2: String): Int {
        this.word1 = word1
        this.word2 = word2
        this.memo = Array(word1.length) { Array(word2.length) { null } }

        return v(word1.length, word2.length)
    }

    /**
     * Recursively finds the minimum edit distance score.
     *
     * Uses as optimal subproblem a prefix of word1 and word2 with length i and j
     * respectively, where we consider the possibilities of the last pair of
     * characters.
     */
    fun v(i: Int, j: Int): Int {
        val prefix1 = word1.subSequence(0, i)
        val prefix2 = word2.subSequence(0, j)

        if (prefix1.isEmpty() && prefix2.isEmpty()) {
            return 0 // Base case, no score for two empty strings
        }
        if (prefix2.isEmpty()) {
            // Base case: prefix2 is empty while prefix1 has length i. There are i delete
            // operations needed to go from prefix1 to prefix2.
            return i
        }
        if (prefix1.isEmpty()) {
            // Base case: prefix1 is empty while prefix2 has length j. We need j insert operations.
            return j
        }

        // Recurse, if we did not yet encounter this subproblem before
        if (memo[i - 1][j - 1] == null) {
            memo[i - 1][j - 1] = listOf(
                // Match or mismatch of the last character (cost of 0 on match, else cost of 1 for a replacement)
                v(i - 1, j - 1) + if (prefix1.last() == prefix2.last()) 0 else 1,
                // Deletion of the last character of prefix1 (cost of 1)
                v(i - 1, j) + 1,
                // Insert of the last character of prefix2 (cost of 1)
                v(i, j - 1) + 1,
            ).min()
        }

        return memo[i - 1][j - 1]!!
    }
}
