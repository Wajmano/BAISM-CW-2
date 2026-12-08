package com.example.baismcw2

object Calculator {

    fun add(a: Int, b: Int): Int = a + b

    fun subtract(a: Int, b: Int): Int = a - b

    fun isEven(n: Int): Boolean = n % 2 == 0

    fun factorial(n: Int): Long {
        require(n >= 0) { "n musi być >= 0" }
        var result = 1L
        for (i in 2..n) {
            result *= i
        }
        return result
    }
}
