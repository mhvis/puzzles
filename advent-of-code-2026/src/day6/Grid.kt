package nl.maartenvisscher.aoc2026.day6

class Grid {
    private val lights = HashMap<Int, Light>()

    fun getLightById(id: Int): Light = lights.getOrPut(id) { Light(this, id) }

    fun getLightWithMostConnections(): Light = lights.values.maxBy { it.getConnections().size }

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
            return grid
        }
    }
}
