package nl.maartenvisscher.projecteuler.problems

import java.math.BigInteger

// 1*1 + 3*3 + 5*5 + 7*7 + ...
// = 1 + 9 + 25 + 49 + 81 + 121
// =   8   16   24   32   40

class ProblemZero(val n: Int = 955000) {
    fun naive(): BigInteger {
        var result = BigInteger.ZERO
        for (i in 1..n step 2) {
            result += i.toBigInteger() * i.toBigInteger()
        }
        return result
    }
}

fun main() {
    println(ProblemZero().naive())
}
