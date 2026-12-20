package nl.maartenvisscher.aoc2026.day7

import java.util.*
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Solution using a linear system of equations.
 *
 * Implementation is based on pseudocode of basic Gaussian elimination, to reduce
 * an augmented matrix to reduced row echelon form.
 */

fun swapRows(m: Array<DoubleArray>, i: Int, j: Int) {
    val t = m[i]
    m[i] = m[j]
    m[j] = t
}

/**
 * Puts the given matrix in reduced row echelon form.
 *
 * Uses Gaussian elimination.
 */
fun reducedRowEchelonForm(m: Array<DoubleArray>) {
    val rows = m.size
    val cols = m[0].size

    var pivotRow = 0
    var pivotCol = 0

    while (pivotRow < rows && pivotCol < cols) {
        // Partial pivot
        var maxRow = pivotRow
        for (i in (pivotRow + 1)..<rows) {
            if (abs(m[i][pivotCol]) > abs(m[maxRow][pivotCol])) {
                maxRow = i
            }
        }

        // Column has no leading entry, move to next column
        if (equalsWithDelta(m[maxRow][pivotCol], 0.0)) {
            pivotCol++
            continue
        }

        swapRows(m, pivotRow, maxRow)

        // Scale pivot row to make the leading entry 1
        val pivot = m[pivotRow][pivotCol]
        for (i in pivotCol..<cols) {
            m[pivotRow][i] /= pivot
        }

        // Gaussian elimination above and below to directly get a reduced row echelon form
        for (i in 0..<rows) {
            if (i != pivotRow) {
                val factor = m[i][pivotCol] // (Leading entry is 1, so no need to divide by it)
                for (j in pivotCol..<cols) {
                    m[i][j] -= factor * m[pivotRow][j]
                }
            }
        }

        // Advance diagonally
        pivotRow++
        pivotCol++
    }
}

data class Coordinates(val x: Int, val y: Int) {
    override fun toString(): String = "$x,$y"
}

fun equalsWithDelta(a: Double, b: Double): Boolean = abs(a - b) < 1e-6

/**
 * A location has one or more instructions telling about its whereabouts.
 */
data class Location(val name: String, val index: Int) {
    private val instructions = ArrayList<Instruction>()

    fun addInstruction(e: Instruction) = instructions.add(e)
    fun instructions(): List<Instruction> = instructions
}

interface Instruction
class AbsoluteInstruction(val coordinates: Coordinates) : Instruction
class DeltaInstruction(val delta: Coordinates, val from: Location) : Instruction
class BetweenInstruction(val a: Location, val b: Location) : Instruction

/**
 * Extracts a coefficient value from a reduced augmented matrix.
 *
 * The matrix must be an augmented matrix in reduced row echelon form.
 */
fun valueFromReducedAugmentedMatrix(m: Array<DoubleArray>, coefficient: Int): Double {
    // Find the pivot
    var pivotRow = -1
    for (i in m.indices) {
        if (equalsWithDelta(m[i][coefficient], 1.0)) {
            pivotRow = i
            break
        }
    }
    if (pivotRow == -1) {
        throw IllegalArgumentException("Given coefficient does not have a leading/pivot variable that is reduced to 1")
    }

    // Check that all other values in the row and column are 0. If that's the case, we
    // can read the answer from the rightmost column.
    for (i in m.indices) {
        if (i != pivotRow && !equalsWithDelta(m[i][coefficient], 0.0)) {
            throw IllegalArgumentException("Column is not fully reduced")
        }
    }
    for (i in 0..<(m[0].size - 1)) {
        if (i != coefficient && !equalsWithDelta(m[pivotRow][i], 0.0)) {
            throw IllegalArgumentException("This variable is not bound")
        }
    }

    return m[pivotRow][m[0].size - 1]
}

/**
 * An area is a set of locations.
 */
class Area {
    private val locations = HashMap<String, Location>()

    /**
     * Gets a location, creating it if necessary.
     */
    fun location(name: String): Location = locations.getOrPut(name) { Location(name, locations.size) }

    /**
     * Constructs an area from input instructions.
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
                }

                else -> {
                    // Delta instruction
                    val (x, y) = next.split(',').map(String::toInt)
                    val delta = Coordinates(x, y)
                    consumeNext(scanner, "from")
                    val other = location(scanner.next())
                    location.addInstruction(DeltaInstruction(delta, other))
                }
            }
        }
    }

    /**
     * Constructs the augmented matrix for the linear system of equations that describe the instructions.
     */
    fun constructMatrix(forY: Boolean = false): Array<DoubleArray> {
        val cols = locations.size + 1
        val rows = locations.values.map { l -> l.instructions().size }.sum()

        val m = Array(rows) { DoubleArray(cols) }

        // Fill a row in the matrix for each instruction
        var row = 0
        for (location in locations.values) {
            //val locationIndex = locationNames.binarySearch(location.name)
            for (instruction in location.instructions()) {
                m[row][location.index] = 1.0
                when (instruction) {
                    is AbsoluteInstruction -> {
                        m[row][cols - 1] =
                            (if (forY) instruction.coordinates.y else instruction.coordinates.x).toDouble()
                    }

                    is DeltaInstruction -> {
                        m[row][cols - 1] = (if (forY) instruction.delta.y else instruction.delta.x).toDouble()
                        m[row][instruction.from.index] = -1.0
                    }

                    is BetweenInstruction -> {
                        m[row][instruction.a.index] = -0.5
                        m[row][instruction.b.index] = -0.5
                    }
                }
                row++
            }
        }

        return m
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

/**
 * Holds the reduced linear system of equations.
 */
class LocationLinearSystem(val area: Area) {
    private val mX = area.constructMatrix()
    private val mY = area.constructMatrix(forY = true)

    init {
        // Here's where the heavy work is done
        reducedRowEchelonForm(mX)
        reducedRowEchelonForm(mY)
    }

    fun coordinates(location: String) = Coordinates(
        valueFromReducedAugmentedMatrix(mX, area.location(location).index).roundToInt(),
        valueFromReducedAugmentedMatrix(mY, area.location(location).index).roundToInt(),
    )

    fun printCoordinates(location: String) {
        println("$location=${coordinates(location)}")
    }
}

fun main() {
    val area = Area(Scanner(System.`in`))
    val system = LocationLinearSystem(area)

    system.printCoordinates("SHOVEL")
    system.printCoordinates("X")
}
