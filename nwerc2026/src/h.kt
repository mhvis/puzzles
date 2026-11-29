import java.util.Scanner

fun main() {
    val sticker = "NWERC"
    val input = Scanner(System.`in`).nextLine()

    var previous = sticker.length
    var count = 0

    for (char in input) {
        val next = sticker.indexOf(char)
        if (next == -1) {
            throw IllegalArgumentException()
        }

        if (next <= previous) {
            count++
        }
        previous = next
    }

    println(count)
}
