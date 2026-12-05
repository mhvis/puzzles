package nl.maartenvisscher.aoc2026.day5

interface Button {
    /**
     * Returns the result of pressing this button on the given state.
     */
    fun press(state: Int): Int

    companion object {
        fun create(value: String): Button {
            for (button in all()) {
                if (button.toString() == value) {
                    return button
                }
            }
            throw IllegalArgumentException("Not one of the possible buttons: $value")
        }

        /**
         * Returns the result of pressing a sequence of buttons starting from state 0.
         */
        fun pressSequence(seq: Sequence<Button>): Int {
            var state = 0
            for (button in seq) {
                state = button.press(state)
            }
            return state
        }

        /**
         * Returns a list of all possible buttons.
         */
        fun all(): List<Button> {
            val buttons = ArrayList<Button>()
            for (i in 0..9) {
                buttons.add(AppendButton(i))
                buttons.add(MultiplyButton(i))
                buttons.add(DivideButton(i))
                for (j in 0..9) {
                    buttons.add(ReplaceButton(i, j))
                }
            }
            buttons.add(OctalButton())
            buttons.add(BackspaceButton())
            return buttons
        }
    }
}

class AppendButton(val x: Int) : Button {
    override fun press(state: Int): Int = state * 10 + x
    override fun toString(): String = "[$x]"
}

class MultiplyButton(val x: Int) : Button {
    override fun press(state: Int): Int = state * x
    override fun toString(): String = "[*$x]"
}

class DivideButton(val x: Int) : Button {
    override fun press(state: Int): Int = state / x
    override fun toString(): String = "[/$x]"
}

class ReplaceButton(val x: Int, val y: Int) : Button {
    override fun press(state: Int): Int = state.toString().replace(x.toString(), y.toString()).toInt()
    override fun toString(): String = "[$x->$y]"
}

class OctalButton : Button {
    override fun press(state: Int): Int = state.toString(8).toInt()
    override fun toString(): String = "[oct]"
}

class BackspaceButton : Button {
    override fun press(state: Int): Int = state / 10
    override fun toString(): String = "[bksp]"
}
