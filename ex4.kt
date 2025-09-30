package Tp11

fun main() {
    val isEven: (Int) -> Boolean = { x -> x % 2 == 0 }

    val random = List(10) { (1..100).random() }

    for (num in random) {
        if (isEven(num)) {
            println("$num est pair")
        } else {
            println("$num est impair")
        }
    }
}
