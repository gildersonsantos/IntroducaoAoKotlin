package com.example.introducaoaokotlin.funcoes

fun concatena(r: String, s: String): String = "$r$s"
fun capitaliza(r: String): String = r.replaceFirstChar { r.first().uppercase() }
fun capitalizaConcatena(r: String, s: String): String = concatena(capitaliza(r), capitaliza(s))

fun processaTexto(t1: String, t2: String, processa: (String, String) -> String):  String {
    return processa(t1, t2)
}

fun main() {
    val nome = "gilderson"
    val sobrenome = "santos"

//    println(concatena(nome, sobrenome))
//    println(capitaliza(nome))
//    println(capitaliza(sobrenome))
//    println(capitalizaConcatena(nome, sobrenome))

    println(processaTexto(nome, sobrenome, ::concatena))
    println(processaTexto(nome, sobrenome, { a: String, b: String -> "$b$a"}))
    println(processaTexto(nome, sobrenome) { a, b -> "${b.uppercase()}${a.uppercase()}"})
}
