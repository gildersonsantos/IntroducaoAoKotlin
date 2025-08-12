package com.example.introducaoaokotlin.exercicios

inline fun <T> xpto(a: T, b: T, processa: (T, T) -> T): T = processa(a, b)

fun main() {
    println(xpto(2, 3, ::soma))
    println(xpto("Jo", "ão", ::cat))
}