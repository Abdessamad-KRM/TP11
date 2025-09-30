package Tp11

fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}
fun main(){
    val time=calculate(10,8){a,b->a*b}

    println(time)
}