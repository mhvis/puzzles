package nl.maartenvisscher.aoc2026.day4

class Barcode(val barcode: String) {
    /**
     * Returns true when there a sequence of given length is possible.
     *
     * Returns false if any contradictions are found for a repeating sequence of the
     * given length.
     */
    @OptIn(ExperimentalStdlibApi::class)
    fun fitsSequenceOfLength(length: Int): Boolean {
        for (i in 0..<length) {
            if (
                !(i..<barcode.length step length)
                    .asSequence()
                    .map { barcode[it] }
                    .filter { it != '?' }
                    .allEqual()
            ) {
                return false
            }
        }
        return true
    }

    fun minimumSequence(): Int {
        for (i in 1..barcode.length) {
            if (fitsSequenceOfLength(i)) {
                return i
            }
        }
        throw IllegalStateException()
    }
}
