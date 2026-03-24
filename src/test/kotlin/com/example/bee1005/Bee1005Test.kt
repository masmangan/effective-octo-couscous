package com.example.bee1005

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import java.text.DecimalFormat

class Bee1005Test {
    @ParameterizedTest(name = "average({0}, {1}) = {2}")
    @CsvSource(
        "5.0, 7.1, 6.43182",
        "0.0, 7.1, 4.84091",
        "10.0, 10.0, 10.00000"
    )
    fun `Testar a media entre dois numeros`(a: Double, b: Double, expected: Double) {
        val df = DecimalFormat("#.#####")
        val result = AverageCalculator.calculate(a,b)
        assertEquals(expected, result, 0.00001)
        println("average($a, $b) = ${df.format(result)}")
    }
}