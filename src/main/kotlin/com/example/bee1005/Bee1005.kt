package com.example.bee1005

import java.util.Locale

fun main(args: Array<String>) {
    val a = readLine()!!.toDouble()
    val b = readLine()!!.toDouble()
    val media = AverageCalculator.calculate(a, b)
    println("MEDIA = %.5f".format(Locale.US, media))

    }

object AverageCalculator {
    fun calculate(a: Double, b: Double): Double {
        return (a * 3.5 + b * 7.5) / 11.0
    }
}