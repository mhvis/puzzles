package nl.maartenvisscher.aoc2026.day5

class Microwave (val buttons: List<Button>) {
    /**
     * Part One solution.
     */
    fun sumOfAtMostThreePresses(): Int {
        val reachable = HashSet<Int>()

        for (n in 1..3) {
            for (tuple in generateNTuple(n)) {
                reachable.add(Button.pressSequence(tuple.asSequence()))
            }
        }

        return reachable.sum()
    }

    /**
     * Part Two solution.
     */
    fun sumOfAtMostFourDigits(): Int {
        val reachable = HashSet<Int>()

        recursivelyPressAllButtons(0, reachable)

        return reachable.sum()
    }

    private fun recursivelyPressAllButtons(currentState: Int, reachedStates: MutableSet<Int>) {
        reachedStates.add(currentState)

        for (button in buttons) {
            val newState = button.press(currentState)

            // We ignore button presses when the next state has more than four digits, or when
            // that state was already reached earlier.
            if (newState < 10000 && newState !in reachedStates) {
                recursivelyPressAllButtons(newState, reachedStates)
            }
        }
    }

    fun generateNTuple(n: Int = 3): Iterator<List<Button>> {
        return recurseTuples(n, mutableListOf())
    }

    private fun recurseTuples(n: Int, tuple: MutableList<Button>): Iterator<List<Button>> {
        return iterator {
            if (tuple.size == n) {
                yield(tuple)
            } else {
                for (button in buttons) {
                    tuple.add(button)
                    yieldAll(recurseTuples(n, tuple))
                    tuple.removeLast()
                }
            }
        }
    }

    companion object {
        fun createFromString(v: String): Microwave {
            return Microwave(v.split(' ').map { Button.create(it) })
        }
    }
}
