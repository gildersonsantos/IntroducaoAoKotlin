package com.example.introducaoaokotlin.basico

fun main() {
    val tbbt: List<String> = listOf("Sheldon", "Leonard", "Raj", "Howard", "Penny")

    for (personagem in tbbt) {
        println("Personagem (The Big Bang Theory): $personagem")
    }

    val taahm: MutableList<String> = mutableListOf("Charlie", "Alan", "Jake", "Bertha")
    taahm.add("Walden")

    for (i in 0 .. 4) {
        println("Personagem (Two and a half men): ${taahm[i]}")
    }

    val listaInteiros: List<Int> = (0..10).toList()
    listaInteiros.forEach{ println(it) }

    val listaPares: List<Int> = (0..10 step 2).toList()
    listaPares.forEach{ println(it) }
}