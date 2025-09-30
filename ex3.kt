package Tp11

fun main(){
    val random = List(10) { (1..100).random() }

    val sumFunction: (List<Int>) -> Int = { it.sum() }

    val total = sumFunction(random)

    println("List numbers: $random")
    println("La somme des éléments de la liste est: $total")
}