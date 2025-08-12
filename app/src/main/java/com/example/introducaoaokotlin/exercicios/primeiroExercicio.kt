package com.example.introducaoaokotlin.exercicios

fun main() {
    val listaCursos: MutableList<String> = mutableListOf(
        "Sistemas para Dispositivos Móveis",
        "Análise e Desevolvimento de Sistemas"
    )

    listaCursos.add("Técnico em Informática para Internet")
    listaCursos.add("Manutenção de Aeronaves")
    listaCursos.add("Técnico em Células")
    listaCursos.add("Processos Gerenciais")

    val cursosDeSistemas: List<String> = listaCursos.filter{it.contains("Sistemas", ignoreCase = true)}

    // NOTAS: Considerei que a filtragem resultaria em uma lista imutável, mas surgiu a questão de que,
    // se fosse uma subdivisão que precisasse ser modificada depois, um MutableList seria mais adequado.
    // Além disso, surgiu a dúvida sobre o que é mais adequado atualmente: deixar explícito o tipo da lista,
    // como List<>, ou confiar na inferência, já que geralmente o tipo pode ser entendido pelo contexto.

    cursosDeSistemas.forEachIndexed{index, value -> println("$index - $value")}
}