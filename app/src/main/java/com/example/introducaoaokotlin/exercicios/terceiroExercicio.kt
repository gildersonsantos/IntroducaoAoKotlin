package com.example.introducaoaokotlin.exercicios

fun soma(i: Int, j: Int) = i + j

fun cat(i: String, j: String): String = "${i}${j}"

inline fun foo(a: Int, b: Int, processa: (Int, Int) -> Int): Int = processa(a, b)

inline fun bar(a: String, b: String, processa: (String, String) -> String): String = processa(a, b)

fun main() {
    println(foo(10, 20, ::soma))
    println(bar("Ped", "ro", ::cat))
}