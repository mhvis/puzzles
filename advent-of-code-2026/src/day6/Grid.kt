package nl.maartenvisscher.aoc2026.day6

class Grid {
    private val lights = HashMap<Int, Light>()

    // Grid orientation
    var positiveXEdge = 0
        private set
    var positiveYEdge = 0
        private set


    fun getLightById(id: Int): Light = lights.getOrPut(id) { Light(this, id) }

    /**
     * Returns all lights along one of the four diagonals in order.
     *
     * Finds one of the four corners and then follows the diagonal from there.
     */
    fun findDiagonal(): List<Light> {
        val lights = ArrayList<Light>()
        lights.add(findCorner())
        lights.add(lights.last().diagonal())
        while (!lights.last().isCorner()) {
            lights.add(lights.last().diagonal(lights[lights.size - 2]))
        }
        return lights
    }

    fun findMiddle(): Light {
        val diagonal = findDiagonal()
        if (diagonal.size % 2 != 1) {
            throw RuntimeException("Grid has no middle light")
        }
        return diagonal[diagonal.size / 2]
    }

    fun findCorner(): Light = lights.values.first(Light::isCorner)

    fun setOrientation(
        id1: Int,
        coord1: Pair<Int, Int>,
        id2: Int,
        coord2: Pair<Int, Int>,
        id3: Int,
        coord3: Pair<Int, Int>
    ) {
        val light1 = getLightById(id1)
        val light2 = getLightById(id2)
        val light3 = getLightById(id3)

        // Try all possible rotations and flips until all three lights match
        for (i in 0..3) {
            positiveXEdge = i
            for (j in listOf(1, 3)) {
                positiveYEdge = (i + j) % 4

                light1.floodFill(coord1.first, coord1.second)

                if (light2.x == coord2.first && light2.y == coord2.second && light3.x == coord3.first && light3.y == coord3.second) {
                    return
                }

                light1.floodReset()
            }
        }
    }

    companion object {
        /**
         * Parses the connections from standard input.
         */
        fun createFromStdin(): Grid {
            return createFromSequence(generateSequence(::readlnOrNull))
        }

        /**
         * Parses the connections from an instruction manual string.
         */
        fun createFromString(manual: String): Grid {
            return createFromSequence(manual.lineSequence())
        }

        private fun createFromSequence(manual: Sequence<String>): Grid {
            val grid = Grid()
            for (line in manual) {
                val (lightId, connectionIds) = line.split('-')
                for (connectionId in connectionIds.split(',')) {
                    grid.getLightById(lightId.toInt()).addConnection(grid.getLightById(connectionId.toInt()))
                }
            }
            grid.findCorner().unfold()
            return grid
        }
    }
}
