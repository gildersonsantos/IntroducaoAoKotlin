package com.example.introducaoaokotlin.basico

enum class Estilo { PILSEN, PALE_ALE, IPA, NEIPA, APA, RIS }

fun main() {
    val mapCerveja: MutableMap<Estilo, String> = mutableMapOf(
        Pair(Estilo.PILSEN, "Urquell"),
        Pair(Estilo.PALE_ALE, "Dead Pony"),
        Pair(Estilo.IPA, "Fuller's India Pale Ale")
    )

    mapCerveja.put(Estilo.NEIPA, "Everkings")

    mapCerveja[Estilo.APA] = "Sierra Nevada Pale Ale"
    mapCerveja[Estilo.RIS] = "Dua Petroleum"

    mapCerveja.forEach { estilo, cerveja -> println("Uma boa $estilo é $cerveja.") }

    println("Estilos listados:")
    mapCerveja.keys.forEach { println("Estilo: $it") }

    println("Cervejas listadas:")
    mapCerveja.values.forEach { println("Cerveja: $it") }
}