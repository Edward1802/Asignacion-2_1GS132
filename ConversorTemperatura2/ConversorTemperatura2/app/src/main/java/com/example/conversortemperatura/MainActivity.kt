    package com.example.conversortemperatura

    import androidx.appcompat.app.AppCompatActivity
    import android.os.Bundle
    import android.widget.*

    /**
    Nombre: Cristian González	 Cédula: 8-1020-424
    Nombre: Paul Murray	         Cédula: 8-1013-792
    Nombre: Edward Magallón      Cédula: 8-992-1241
    Nombre: Moisés Murgas	     Cédula: 8-1003-179
     */


    class MainActivity : AppCompatActivity() {

        private lateinit var etCelsius: EditText
        private lateinit var tvResultado: TextView
        private val converter = ConvertorTemperatura()

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)

            val test = R.layout.activity_main

            etCelsius = findViewById(R.id.etCelsius)
            tvResultado = findViewById(R.id.tvResultado)

            val btnFahrenheit = findViewById<Button>(R.id.btnFahrenheit)
            val btnKelvin = findViewById<Button>(R.id.btnKelvin)
            val btnRankine = findViewById<Button>(R.id.btnRankine)

            btnFahrenheit.setOnClickListener {
                convertir("F")
            }

            btnKelvin.setOnClickListener {
                convertir("K")
            }

            btnRankine.setOnClickListener {
                convertir("R")
            }
        }

        private fun convertir(tipo: String) {
            val input = etCelsius.text.toString()

            if (input.isEmpty()) {
                tvResultado.text = "Ingrese un valor"
                return
            }

            val celsius = input.toDouble()

            val resultado = when (tipo) {
                "F" -> converter.celsiusaFahrenheit(celsius)
                "K" -> converter.celsiusaKelvin(celsius)
                "R" -> converter.celsiusaRankine(celsius)
                else -> 0.0
            }

            tvResultado.text = when (tipo) {
                "F" -> "Fahrenheit: $resultado °F"
                "K" -> "Kelvin: $resultado K"
                "R" -> "Rankine: $resultado °R"
                else -> ""
            }
        }
    }