package day5

import nl.maartenvisscher.aoc2026.day5.BackspaceButton
import nl.maartenvisscher.aoc2026.day5.Microwave
import nl.maartenvisscher.aoc2026.day5.OctalButton
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class MicrowaveTest {
    private val sampleMicrowave = Microwave.createFromString("[9] [*9] [/2] [1->9] [oct] [bksp]")

    @Test
    fun sumOfAtMostThreePresses() {
        assertEquals(4268, sampleMicrowave.sumOfAtMostThreePresses())
    }

    @Test
    fun sumOfAtMostFourDigits() {
        assertEquals(35332647, sampleMicrowave.sumOfAtMostFourDigits())
    }

    @Test
    fun generateNTuple() {
        val microwave = Microwave(listOf(BackspaceButton(), OctalButton()))
        val twoTuplets = microwave
            .generateNTuple(2)
            .asSequence()
            .map { it.joinToString(" ") }
            .toList()

        assertEquals(listOf("[bksp] [bksp]", "[bksp] [oct]", "[oct] [bksp]", "[oct] [oct]"), twoTuplets)
    }
}
