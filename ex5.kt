package Tp11

fun divide(dividend: Int, divisor: Int): Any {
    return try {
        dividend / divisor
    } catch (e: ArithmeticException) {
        "Erreur: Division par zéro"
    }
}

fun main() {
    val dividend = 10
    val divisor = 0

    val result = divide(dividend, divisor)
    println(result)
}
