package com.example.conversortemperatura

/**
 * Clase que se encargada de la lógica de conversión de temperaturas.
 * Sigue el principio de encapsulamiento al separar la lógica del MainActivity.
 */
class ConvertorTemperatura {

    // Convierte los grados Celsius a Fahrenheit
    fun celsiusaFahrenheit(celsius: Double): Double {
        return (celsius * 9/5) + 32
    }

    // Convierte   los grados Celsius a Kelvin
    fun celsiusaKelvin(celsius: Double): Double {
        return celsius + 273.15
    }

    // Convierte los grados Celsius a Rankine
    fun celsiusaRankine(celsius: Double): Double {
        return (celsius + 273.15) * 9/5
    }
}