package day4

import nl.maartenvisscher.aoc2026.day4.Barcode
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class BarcodeTest {
    @Test
    fun minimumSequence() {
        assertEquals(3, Barcode("rgbrgbrgbr").minimumSequence())
        assertEquals(2, Barcode("?rv").minimumSequence())
        assertEquals(5, Barcode("o??v???y").minimumSequence())
        assertEquals(1, Barcode("??b?????").minimumSequence())
        assertEquals(1, Barcode("???").minimumSequence())
        assertEquals(16, Barcode("rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r").minimumSequence())
    }
}
