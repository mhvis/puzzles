package nl.maartenvisscher.aoc2026.day6

class Light(val grid: Grid, val id: Int) {
    private val connections = HashSet<Light>()

    fun addConnection(other: Light) {
        if (this.grid != other.grid) {
            throw IllegalArgumentException("Other light must belong to the same grid")
        }

        this.connections.add(other)
        other.connections.add(this)
    }

    fun getConnections(): Set<Light> = connections

    fun isCorner(): Boolean = connections.size == 2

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
