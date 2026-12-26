package nl.maartenvisscher.aoc2026.day9

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class BoardTest {
    val example1 = Board(
        """
        ...#..
        ......
        F...F.
        L..7..
        ......
        ...#..
        """.trimIndent()
    )

    val example2 = Board(
        """
        F-7
        |#|
        L-J
        """.trimIndent()
    )

    val example3 = Board(
        """
        ..........
        .|.F..|...
        ..|....-..
        ...L.F-..J
        L...#...-.
        .....-...|
        ..7#L..|..
        |.........
        ..||..-.-.
        ..........
        """.trimIndent()
    )


    @Test
    fun fillPartialBoardPrintTime1() {
        assertEquals(290521, example1.fillBoard(false).printTime().intValueExact())
    }

    @Test
    fun fillPartialBoardPrintTime2() {
        assertEquals(50104, example2.fillBoard(false).printTime().intValueExact())
    }

    @Test
    fun fillPartialBoardPrintTime3() {
        assertEquals(1853455, example3.fillBoard(false).printTime().intValueExact())
    }

    @Test
    fun fillCompleteBoardPrintTime1() {
        assertEquals(662985, example1.fillBoard(true).printTime().intValueExact())
    }

    @Test
    fun fillCompleteBoardPrintTime3() {
        assertEquals(2663193, example3.fillBoard(true).printTime().intValueExact())
    }

    @Test
    fun fillBoard1Full() {
        example1.fillBoard(true)
        assertEquals(
            """
            F-7#F7
            L7|FJ|
            FJLJFJ
            L7F7L7
            FJ|L7|
            L-J#LJ
            """.trimIndent(), example1.toString()
        )
    }

    @Test
    fun fillBoard1Partial() {
        example1.fillBoard(false)
        assertEquals(
            """
            F-7#F7
            L.....
            F..JF.
            L..7..
            F.....
            L-J#LJ
            """.trimIndent(), example1.toString()
        )
    }
}
