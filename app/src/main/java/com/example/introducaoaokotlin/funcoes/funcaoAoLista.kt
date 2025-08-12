package com.example.introducaoaokotlin.funcoes

fun inverte(s: String) = s.reversed()

fun List<String>.aplica(processa: (String) -> String): List<String> {
    val listaProcessada: MutableList<String> = mutableListOf()

    for (item in this) {
        listaProcessada.add(processa(item))
    }
    return listaProcessada
}

fun main() {
    println(inverte("Gilderson"))

    val listaNomes = listOf("João", "Marina", "Marcos", "Julie", "Ana")
    listaNomes.aplica(::inverte).forEach( ::println )
    listaNomes.aplica(::inverte).forEach{ nomeProcessado: String -> println(nomeProcessado) }
    listaNomes.aplica{capitaliza(it)}.forEach{ println(it) }
}