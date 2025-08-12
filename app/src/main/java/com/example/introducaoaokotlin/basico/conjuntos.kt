package com.example.introducaoaokotlin.basico

fun main() {
    val setPaises: MutableSet<String> = mutableSetOf("BRASIL", "ARGENTINA", "URUGUAI")
    do {
        print("Entre com o nome de um país: ")
        val pais: String? = readLine()

        if (!pais.isNullOrEmpty()) {
            setPaises.add(pais.uppercase())
        }
    } while (!pais.isNullOrEmpty())

    print("Países inseridos:")

    setPaises.forEach { println("País: $it") }
}