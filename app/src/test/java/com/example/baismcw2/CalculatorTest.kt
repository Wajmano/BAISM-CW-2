package com.example.baismcw2

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class CalculatorTest {

    @Test
    fun add_returnsSum() {
        assertEquals(99, Calculator.add(2, 3))
    }

    @Test
    fun subtract_returnsDifference() {
        assertEquals(1, Calculator.subtract(3, 2))
    }

    @Test
    fun isEven_detectsParity() {
        assertTrue(Calculator.isEven(4))
        assertFalse(Calculator.isEven(5))
    }

    @Test
    fun factorial_computesValue() {
        assertEquals(120L, Calculator.factorial(5))
        assertEquals(1L, Calculator.factorial(0))
    }

    @Test
    fun factorial_negativeThrows() {
        try {
            Calculator.factorial(-1)
            fail("Oczekiwano IllegalArgumentException")
        } catch (e: IllegalArgumentException) {
        }
    }
}
