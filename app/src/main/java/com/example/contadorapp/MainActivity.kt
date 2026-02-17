package com.example.contadorapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var contador = 0
    private lateinit var textViewCounter: TextView
    private lateinit var counterFragment: CounterFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Vincular los elementos visuales
        textViewCounter = findViewById(R.id.textViewCounter)
        val buttonIncrement = findViewById<Button>(R.id.buttonIncrement)
        val buttonDecrement = findViewById<Button>(R.id.buttonDecrement)

        // Recuperar el contador si la pantalla se rotó
        if (savedInstanceState != null) {
            contador = savedInstanceState.getInt("CLAVE_CONTADOR", 0)
            textViewCounter.text = contador.toString()
        }

        // Cargar el Fragmento
        if (savedInstanceState == null) {
            // Si es la primera vez que se abre la app, se crea el fragmento
            counterFragment = CounterFragment()
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, counterFragment)
                .commit()
        } else {
            // Si la pantalla rotó, se recupera el fragmento que ya existía
            counterFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainer) as CounterFragment
        }

        // Lógica de los botones
        buttonIncrement.setOnClickListener {
            contador++
            actualizarTextos()
        }

        buttonDecrement.setOnClickListener {
            contador--
            actualizarTextos()
        }
    }

    // Función auxiliar para actualizar ambos textos a la vez
    private fun actualizarTextos() {
        textViewCounter.text = contador.toString()
        counterFragment.actualizarContador(contador)
    }

    // El ciclo de vida. Aquí se guarda el número antes de que la Activity se destruya por rotación
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("CLAVE_CONTADOR", contador)
    }
}