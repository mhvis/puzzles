package nl.maartenvisscher.projecteuler.problems

fun main() {
    var result = 0

    for (i in 3..<1000 step 3) {
        result += i
    }

    for (i in 5..<1000 step 5) {
        result += i
    }

    // Subtract the double occurrences; multiples of 3*5
    for (i in (3 * 5)..<1000 step (3 * 5)) {
        result -= i
    }

    println(result)
}
