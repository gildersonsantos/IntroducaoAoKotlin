package com.example.introducaoaokotlin.funcoes

fun media(vararg valores: Double): Double {
    var media = 0.0

    for (valor in valores) {
        media += valor / valores.size
    }

    return media
}

fun main() {
    println("Média: ${media(1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0)}")

    val listaValores = listOf(1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0)

    println("Média: ${media(*listaValores.toDoubleArray())}")
}