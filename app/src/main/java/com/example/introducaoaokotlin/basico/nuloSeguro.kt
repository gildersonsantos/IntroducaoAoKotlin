package com.example.introducaoaokotlin.basico

fun main() {
    var entrada: String? = null

    println("Digite uma entrada: ")
    entrada = leiaEntrada()

    if (entrada != null) {
        println("Foram lidos ${entrada.length} caracteres.")
    }

    println("Foram lidos ${entrada?.length} caracteres.") // Tenta ler ou senão vem null escrito
    println("Foram lidos ${entrada!!.length} caracteres.") // Força a leitura da variavel
}

fun leiaEntrada(): String? {
    return try {
        val entrada = readln()
        entrada
    } catch (rte: RuntimeException) {
        null
    }
}