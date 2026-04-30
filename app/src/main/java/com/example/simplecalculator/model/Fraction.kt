package com.example.simplecalculator.model

import kotlin.math.abs

class Fraction(var numerator: Long, var denominator: Long) {

    init {
        require(denominator != 0L) { "Знаменатель не может быть нулем" }
        simplify()
    }

    // Нахождение НОД
    private fun gcd(a: Long, b: Long): Long {
        var x = abs(a)
        var y = abs(b)
        while (y != 0L) {
            x %= y
            val temp = x
            x = y
            y = temp
        }
        return x
    }

    private fun simplify() {
        val common = gcd(numerator, denominator)
        numerator /= common
        denominator /= common
        if (denominator < 0) {
            numerator = -numerator
            denominator = -denominator
        }
    }

    fun plus(other: Fraction): Fraction {
        return Fraction(
            this.numerator * other.denominator + other.numerator * this.denominator,
            this.denominator * other.denominator
        )
    }

    fun minus(other: Fraction): Fraction = plus(Fraction(-other.numerator, other.denominator))

    fun times(other: Fraction): Fraction = Fraction(numerator * other.numerator, denominator * other.denominator)

    fun div(other: Fraction): Fraction = Fraction(numerator * other.denominator, denominator * other.numerator)

    // получение  целой части, числителя и знаменателя для правильной дроби
    fun toMixedNumber(): Triple<Long, Long, Long> {
        val whole = numerator / denominator
        val remNumerator = abs(numerator % denominator)
        return Triple(whole, remNumerator, denominator)
    }

    fun toDecimal(precision: Int): String {
        val value = numerator.toDouble() / denominator.toDouble()
        return "%.${precision}f".format(value)
    }
}