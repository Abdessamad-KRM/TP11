package Tp11


fun main() {
    val random = List(10) { (1..100).random() }

    val sup = random.filter { it > 10 }

    println("List number: $random")
    println("Nombres superieur a 10: $sup")
}
