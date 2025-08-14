package com.example.becas.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.becas.R
import com.example.becas.data.PostulacionProvider

class HistorialActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historial)

        val toolbar: Toolbar = findViewById(R.id.toolbarHistorial)
        setSupportActionBar(toolbar)
        supportActionBar?.apply {
            title = "Historial"
            setDisplayHomeAsUpEnabled(true)
        }

        val historialText = findViewById<TextView>(R.id.txtHistorial)
        val historial = PostulacionProvider.obtenerPostulaciones(this)

        historialText.text = historial.joinToString("\n\n") {
            "Nombre: ${it.nombre}\nTipo: ${it.tipoBeca}\nEstado: ${it.estado}"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
