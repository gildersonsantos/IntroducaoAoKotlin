package com.example.introducaoaokotlin.basico

import kotlin.random.Random

fun main() {
    var nome: String = "Samuel"
    nome = "Gilderson"
    var sobrenome: String = "Samuel"

    val nomeCompleto: String = "$nome $sobrenome Damasceno Santos"
    println("Costumam me chamar de $nome, mas meu nome completo é $nomeCompleto.")

    val idade: Int
    idade = 22

    println("Atualmente, tenho $idade anos. Uma curiosidade: meu nome possui ${nome.length} letras.")
    println("Outra curiosidade: meu sobrenome possui ${sobrenome.count()} letras.")
    println("\nEngraçado que se os valores se invertessem, ainda faria sentido, né?")

    val altura: Float = 1.75f
    val diaDeNascimento = 17
    val mesDeNascimento: String = "Janeiro"

    println("\nTenho $altura metros de altura.")
    println("Nasci no dia $diaDeNascimento de $mesDeNascimento.")

    val peso: String = 79.toLong().toFloat().toDouble().toString()

    println("\nTenho $peso de peso.")

    val indefinido: Any = retornaUmTipoSorteado()
    val inteiro: Int? = indefinido as? Int
    val float: Float? = indefinido as? Float
    val double: Double? = indefinido as? Double
    val string: String? = indefinido as? String
    val boolean: Boolean? = indefinido as? Boolean

    println("Inteiro: $inteiro\n Float: $float\n Double: $double\n String: $string\n Boolean: $boolean")

    if (indefinido is Int) {
        println("$indefinido")
    }
}

fun retornaUmTipoSorteado(): Any {
    val numeroSorteado = Random(System.currentTimeMillis()).nextInt(6)

    return when (numeroSorteado) {
        0 -> numeroSorteado            // Int
        1 -> numeroSorteado.toFloat()  // Float
        2 -> numeroSorteado.toDouble() // Double
        3 -> numeroSorteado.toString() // String
        4 -> true                      // Boolean
        5 -> false                     // Boolean
        else -> Any()                  // Caso padrão
    }
}
