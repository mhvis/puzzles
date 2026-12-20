package nl.maartenvisscher.aoc2026.day7.failattempt

import java.util.Scanner

/**
 * I wanted to go for a top-down recursive (BFS?) approach but couldn't get it to
 * work. So now it's a bottom up resolve fill algorithm that starts from the bottom
 * absolute nodes (X is at).
 */

data class Coordinates(val x: Int, val y: Int) {
    operator fun plus(other: Coordinates) = Coordinates(x + other.x, y + other.y)
    operator fun minus(other: Coordinates) = -other + this
    operator fun unaryMinus() = Coordinates(-x, -y)
    operator fun times(scalar: Int) = Coordinates(x * scalar, y * scalar)
    operator fun div(scalar: Int) = Coordinates(x / scalar, y / scalar)
}

/**
 * A location has one or more instructions telling about its whereabouts.
 */
data class Location(val name: String) {
    private val instructions = ArrayList<Instruction>()
    private var coordinates: Coordinates? = null

    fun addInstruction(e: Instruction) = instructions.add(e)
    fun isResolved() = coordinates != null
    fun resolvedCoordinates() = coordinates!!

    /**
     * Resolves this location.
     *
     * In case the resolve succeeded, adjacent locations may become resolvable, so we
     * recursively resolve them.
     */
    fun resolve() {
        // Already resolved
        if (coordinates != null) {
            return
        }

        for (instruction in instructions) {
            if (instruction.canResolve()) {
                coordinates = instruction.coordinates()
                break
            }
        }

        // When resolved, recursively resolve all adjacent locations
        if (coordinates != null) {
            for (instruction in instructions) {
                for (location in instruction.adjacentLocations()) {
                    location.resolve()
                }
            }
        }
    }

    fun printWithCoordinates() {
        println("$name=${coordinates!!.x},${coordinates!!.y}")
    }
}

interface Instruction {
    /**
     * Should return true when the locations necessary to resolve this instruction are known.
     */
    fun canResolve(): Boolean

    /**
     * Computes the coordinates when applying this instruction.
     *
     * Throws an exception when the required locations are not yet resolved.
     */
    fun coordinates(): Coordinates

    /**
     * Returns all locations for this instruction *except the subject location*.
     *
     * E.g. for a delta instruction it only returns the opposite location, not the one
     * this instruction is aimed at.
     */
    fun adjacentLocations(): List<Location>
}

class AbsoluteInstruction(val coordinates: Coordinates) : Instruction {
    override fun canResolve() = true
    override fun coordinates() = coordinates
    override fun adjacentLocations() = emptyList<Location>()
}

class DeltaInstruction(val delta: Coordinates, val from: Location) : Instruction {
    override fun canResolve() = from.isResolved()
    override fun coordinates() = from.resolvedCoordinates() + delta
    override fun adjacentLocations() = listOf(from)
}

/**
 * This location lies in between the two given locations.
 */
class BetweenInstruction(val a: Location, val b: Location) : Instruction {
    override fun canResolve() = a.isResolved() && b.isResolved()
    override fun coordinates() = a.resolvedCoordinates() + (b.resolvedCoordinates() - a.resolvedCoordinates()) / 2
    override fun adjacentLocations() = listOf(a, b)
}

/**
 * Opposite of the between instruction.
 *
 * This location lies in the direction opposite of when going from the middle
 * location to the other location.
 */
class BeyondInstruction(val middle: Location, val other: Location) : Instruction {
    override fun canResolve() = middle.isResolved() && other.isResolved()
    override fun coordinates() = middle.resolvedCoordinates() * 2 - other.resolvedCoordinates()
    override fun adjacentLocations() = listOf(middle, other)
}

/**
 * An area is a set of locations.
 */
class Area {
    private val locations = HashMap<String, Location>()

    /**
     * Gets a location, creating it if necessary.
     */
    fun location(name: String): Location = locations.getOrPut(name) { Location(name) }

    /**
     * Constructs an area from input instructions.
     *
     * Directly resolves the location coordinates.
     */
    constructor(scanner: Scanner) {
        while (scanner.hasNext()) {
            val location = location(scanner.next())
            consumeNext(scanner, "is")
            when (val next = scanner.next()) {
                "at" -> {
                    val (x, y) = scanner.next().split(',').map(String::toInt)
                    location.addInstruction(AbsoluteInstruction(Coordinates(x, y)))
                }

                "between" -> {
                    val a = location(scanner.next())
                    consumeNext(scanner, "and")
                    val b = location(scanner.next())
                    location.addInstruction(BetweenInstruction(a, b))
                    // If this location lies between a and b, we can also resolve the location of a and
                    // b using the other one and the middle location
                    a.addInstruction(BeyondInstruction(location, b))
                    b.addInstruction(BeyondInstruction(location, a))
                }

                else -> {
                    // Delta instruction
                    val (x, y) = next.split(',').map(String::toInt)
                    val delta = Coordinates(x, y)
                    consumeNext(scanner, "from")
                    val other = location(scanner.next())

                    // Delta instructions can work both ways! We put them on both sides.
                    location.addInstruction(DeltaInstruction(delta, other))
                    other.addInstruction(DeltaInstruction(-delta, location))
                }
            }
        }

        resolveAll()
    }

    /**
     * Resolves all locations in the area.
     */
    fun resolveAll() {
        for (location in locations.values) {
            location.resolve()
        }
    }
}

/**
 * Utility function to consume a token from input without using it.
 */
private fun consumeNext(scanner: Scanner, expected: String) {
    if (scanner.next() != expected) {
        throw RuntimeException("Unexpected input")
    }
}

fun main() {
    val area = Area(Scanner(System.`in`))
    area.location("X").resolve()
    area.location("SHOVEL").printWithCoordinates()
    area.location("X").printWithCoordinates()
}
