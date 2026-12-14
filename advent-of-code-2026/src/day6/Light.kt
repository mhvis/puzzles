package nl.maartenvisscher.aoc2026.day6

class Light(val grid: Grid, val id: Int) {
    private val connections = HashSet<Light>()

    /**
     * After unfolding, contains the (at most) four edges in order top (0) right (1) bottom (2) left (3).
     */
    private val edges = Array<Light?>(4) { null }

    var x: Int? = null
    var y: Int? = null

    fun addConnection(other: Light) {
        if (this.grid != other.grid) {
            throw IllegalArgumentException("Other light must belong to the same grid")
        }

        this.connections.add(other)
        other.connections.add(this)
    }

    fun isCorner(): Boolean = connections.size == 2

    fun unfold() {
        if (connections.size != 2) {
            throw IllegalArgumentException("Unfolding must start at a corner")
        }
        // The first two edges (right/bottom) are chosen arbitrary
        setEdge(1, connections.first())
        setEdge(2, connections.last())

        // Finish the top left square
        unfoldToSquare(1, 2)

        // Unfold two complete sides of the grid
        followEdge(2).unfoldSideRecursive(2, 1)
        followEdge(1).unfoldSideRecursive(1, 2)

        // Unfold the remaining
        followEdge(1).followEdge(2).unfoldRowsRecursive(1, 2)
    }

    fun floodFill(x: Int, y: Int) {
        if (this.x != null) {
            return
        }
        this.x = x
        this.y = y

        edges[grid.positiveXEdge]?.floodFill(x + 1, y)
        edges[(grid.positiveXEdge + 2) % 4]?.floodFill(x - 1, y)
        edges[grid.positiveYEdge]?.floodFill(x, y + 1)
        edges[(grid.positiveYEdge + 2) % 4]?.floodFill(x, y - 1)
    }

    fun floodReset() {
        if (this.x == null) {
            return
        }
        this.x = null
        this.y = null

        edges[0]?.floodReset()
        edges[1]?.floodReset()
        edges[2]?.floodReset()
        edges[3]?.floodReset()
    }

    /**
     * Returns the neighboring light in the given direction.
     */
    fun followEdge(direction: Int): Light = this.edges[direction]!!

    private fun setEdge(direction: Int, other: Light) {
        val reverseDirection = (direction + 2) % 4

        // Let's check that we're not overriding an edge
        if (this.edges[direction] != null || other.edges[reverseDirection] != null) {
            throw IllegalArgumentException("Edge is already set")
        }

        this.edges[direction] = other
        other.edges[reverseDirection] = this
    }

    /**
     * Given two unfolded direct edges, constructs the remaining edges to make a square.
     *
     * 4--9
     * |  |
     * 1--6
     *
     * If we're light 4 and give the edges to 1 and 9, this will construct the edges
     * from 1 and 9 towards 6.
     */
    private fun unfoldToSquare(direction1: Int, direction2: Int) {
        // Find the common light
        val l = commonOtherLight(edges[direction1]!!, edges[direction2]!!)
        edges[direction1]!!.setEdge(direction2, l)
        edges[direction2]!!.setEdge(direction1, l)
    }

    /**
     * If there's exactly one not yet unfolded light, it is put on the given edge.
     */
    private fun unfoldRemainingLight(direction: Int) {
        val unfolded = edges.filterNotNull().count()
        if (connections.size != unfolded + 1) {
            throw IllegalArgumentException("Not yet exactly one not unfolded light")
        }
        for (connection in this.connections) {
            if (connection !in this.edges) {
                setEdge(direction, connection)
                return
            }
        }
    }

    /**
     * Unfolds an entire side edge of the grid.
     */
    private fun unfoldSideRecursive(direction: Int, perpendicular: Int) {
        if (isCorner()) {
            return // Reached the other corner
        }

        unfoldRemainingLight(direction)
        unfoldToSquare(direction, perpendicular)

        followEdge(direction).unfoldSideRecursive(direction, perpendicular)
    }

    private fun unfoldRowsRecursive(direction: Int, perpendicular: Int) {
        val nextLight = edges[direction]
        if (nextLight != null) {
            unfoldRowRecursive(perpendicular, direction)
            nextLight.unfoldRowsRecursive(direction, perpendicular)
        }
    }

    private fun unfoldRowRecursive(direction: Int, perpendicular: Int) {
        val nextLight = edges[direction]
        if (nextLight != null) {
            unfoldToSquare(direction, perpendicular)
            nextLight.unfoldRowRecursive(direction, perpendicular)
        }
    }

    /**
     * Returns the diagonal light when there is only one, i.e. this is a corner light.
     */
    fun diagonal(): Light {
        if (connections.size != 2) {
            throw IllegalArgumentException("This light has not exactly one diagonal light")
        }
        return commonOtherLight(connections.first(), connections.last())
    }

    /**
     * Finds the diagonal light that is opposite to the given diagonal light.
     */
    fun diagonal(opposite: Light): Light {
        if (connections.size != 4) {
            throw IllegalArgumentException("This light has no opposite diagonal light")
        }
        val other = connections.filter { l -> !l.connections.contains(opposite) }
        return commonOtherLight(other.first(), other.last())
    }

    /**
     * Returns the other light that a and b are both connected to, that is not this light.
     */
    private fun commonOtherLight(a: Light, b: Light): Light {
        val diag = a.connections.intersect(b.connections).filter { l -> l !== this }
        if (diag.size != 1) {
            throw RuntimeException("Unexpected grid layout")
        }
        return diag.first()
    }
}
