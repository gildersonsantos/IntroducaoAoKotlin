package com.example.introducaoaokotlin.funcoes

//fun multiplo(a: Int, b: Int): Boolean {
//    val c: Int = a % b
//    if (c == 0) {
//        return true
//    }
//    return false
//}

//fun multiplo(a: Int, b: Int): Boolean { return a % b == 0 }

//fun multiplo(a: Int, b: Int): Boolean = a % b == 0

fun multiplo(a: Int, b: Int) = a % b == 0

fun Int.multiploo(b: Int) = multiplo(this, b)

infix fun Int.multiplooo(b: Int) = this.multiploo(b)

fun restoA(a: Int = 10, b: Int) = a % b
fun restoB(a: Int, b: Int = 2) = restoA(a, b)

fun main() {
    println("10 é multiplo de 5? ${multiplo(10, 5)}")
    println("10 é multiplo de 2? ${10.multiploo(2)}")
    println("10 é multiplo de 3? ${10.multiplooo(3)}")
    println("10 é multiplo de 3? ${10 multiplooo(3)}")
    println("10 é multiplo de 3? ${10 multiplooo 3 }")
    println(restoA(b = 2))
    println(restoB(4))
}

