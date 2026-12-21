package nl.maartenvisscher.aoc2026.day8

import java.math.BigInteger
import java.util.*
import kotlin.math.max
import kotlin.math.min

/**
 * 'Square root' approach.
 *
 * This approach extends the seed up to the square root of where the password is.
 * It uses the following formula [1], where i is the index of a character in the
 * extended seed, and n is the seed length.
 *
 * [1] j = (i(i+1))/2 + n
 *
 * This formula finds j, which is the start index where the same sequence starting
 * at i of length (i+1) occurs again, but then in reverse.
 */
fun bigPasswordFinder(input: PasswordParameters): String {
    val builder = StringBuilder(input.seed)
    val n = input.seed.length

    // End index (exclusive) of the password in the extended seed
    val endIndex = input.passwordOffset + input.passwordLength.toBigInteger()

    // Find out how far we need to extend the seed (square root of the password offset)
    var i = 0
    while (j(i, n) + i.toBigInteger() < endIndex) {
        i++
    }

    // Extend the seed to the required length
    val requiredLength = i * 2 + 1
    var step = 1
    while (builder.length < requiredLength) {
        builder.append(builder.substring(step - 1, step - 1 + step).reversed())
        step++
    }

    // Read the password from the seed
    val result = StringBuilder()
    while (result.length < input.passwordLength) {
        val segment = builder.substring(i, i * 2 + 1).reversed()
        val segmentPasswordIndex = (input.passwordOffset - j(i, n)).intValueExact()

        result.insert(
            0, segment.substring(
                max(0, segmentPasswordIndex),
                min(segment.length, segmentPasswordIndex + input.passwordLength)
            )
        )
        i--
    }

    return result.toString()
}

fun j(i: Int, n: Int): BigInteger = i.toBigInteger() * (i + 1).toBigInteger() / 2.toBigInteger() + n.toBigInteger()

/**
 * Parses and represents the puzzle input.
 *
 * @param passwordOffset 0-based start index of the password in the extended seed sequence
 */
data class PasswordParameters(val seed: String, val passwordOffset: BigInteger, val passwordLength: Int) {
    fun secondPart(): PasswordParameters =
        PasswordParameters(seed, passwordOffset + BigInteger("100000000000000"), passwordLength)

    companion object {
        fun fromStdin(): PasswordParameters = fromScanner(Scanner(System.`in`))
        fun fromScanner(scanner: Scanner): PasswordParameters {
            if (scanner.next() != "Seed:") {
                throw IllegalArgumentException("Unexpected input")
            }
            val seed = scanner.next()
            if (scanner.next() != "Password" || scanner.next() != "start:") {
                throw IllegalArgumentException("Unexpected input")
            }
            val passwordStart = scanner.nextInt()
            if (scanner.next() != "Password" || scanner.next() != "length:") {
                throw IllegalArgumentException("Unexpected input")
            }
            val passwordLength = scanner.nextInt()

            return PasswordParameters(seed, (passwordStart - 1).toBigInteger(), passwordLength)
        }
    }
}

fun main() {
    val part1 = PasswordParameters.fromStdin()
    val part2 = part1.secondPart()
    println(bigPasswordFinder(part1))
    println(bigPasswordFinder(part2))
}
