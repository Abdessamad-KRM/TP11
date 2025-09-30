package Tp11

class NegativeNumberException(message: String) : Exception(message)

fun convertToInt(value: String): Int {
    return try {
        val number = value.toInt()

        if (number < 0) {
            throw NegativeNumberException("Le nombre ne peut pas être négatif: $number")
        }

        number
    } catch (e: NumberFormatException) {
        println("Erreur: La chaîne '$value' ne peut pas être convertie en entier.")
        -1
    }
}

fun main() {
    println(convertToInt("42"))
    println(convertToInt("abc"))
    println(convertToInt("-5"))
}
