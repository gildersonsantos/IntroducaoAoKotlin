package com.example.introducaoaokotlin.exercicios

// Funções de alta ordem
fun processaInteiro(i: Int, f: (Int) -> Int): Int {
    return f(i)
}

fun processaInteiros(i: Int, j: Int, f: (Int, Int) -> Int): Int {
    return f(i, j)
}

// Funções
fun somaSegundaVersao(i: Int, j: Int): Int {
    return i + j
}

// NOTA: Alterei o nome da função para evitar ambiguidade com outra função similar utilizada em exercícios anteriores.
// Por isso, optei por chamar esta versão de somaSegundaVersao.

fun multiplica(i: Int, j: Int): Int {
    return i * j
}

fun raizQuadrada(numero: Int): Int {
    for (n in 1..numero) {
        if (n * n == numero)
            return n
    }
    return -1
}

// Main
fun main() {
    println(processaInteiro(2, ::raizQuadrada))
    println(processaInteiros(2, 5, ::somaSegundaVersao))
    println(processaInteiros(2, 5, ::multiplica))
}