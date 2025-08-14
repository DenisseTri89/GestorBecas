package com.example.becas.ui

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.becas.R
import com.example.becas.data.Postulacion
import com.example.becas.data.PostulacionManager
import com.example.becas.data.PostulacionProvider
import com.example.becas.utils.MessageSender


class DetallePostulacionActivity : AppCompatActivity() {

    private lateinit var txtNombre: TextView
    private lateinit var txtTipoBeca: TextView
    private lateinit var checklistLayout: LinearLayout
    private lateinit var btnAprobar: Button
    private lateinit var btnRechazar: Button
    private lateinit var postulacion: Postulacion

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_postulacion)

        txtNombre = findViewById(R.id.txtNombreDetalle)
        txtTipoBeca = findViewById(R.id.txtTipoBecaDetalle)
        checklistLayout = findViewById(R.id.checklistLayout)
        btnAprobar = findViewById(R.id.btnAprobar)
        btnRechazar = findViewById(R.id.btnRechazar)

        val nombre = intent.getStringExtra("postulacion_nombre")
        postulacion = PostulacionProvider.obtenerPostulacionPorNombre(this, nombre!!) ?: return

        txtNombre.text = postulacion.nombre
        txtTipoBeca.text = "Tipo de beca: ${postulacion.tipoBeca}"

        cargarChecklist()

        btnAprobar.setOnClickListener {
            val todosCumplen = postulacion.requisitos.values.all { it }
            if (todosCumplen) {
                enviarResultado("Aprobada")
            } else {
                Toast.makeText(this, "No todos los requisitos han sido cumplidos", Toast.LENGTH_SHORT).show()
            }
        }

        btnRechazar.setOnClickListener {
            mostrarDialogoRechazo()
        }
    }

    private fun cargarChecklist() {
        checklistLayout.removeAllViews()
        for ((requisito, cumple) in postulacion.requisitos) {
            val switch = Switch(this).apply {
                text = requisito
                isChecked = cumple
                textSize = 16f
                setPadding(0, 16, 0, 16)
                setOnCheckedChangeListener { _, isChecked ->
                    postulacion.requisitos[requisito] = isChecked
                }
            }
            checklistLayout.addView(switch)
        }
    }

    private fun enviarResultado(estado: String, motivo: String? = null) {
        postulacion.estado = estado
        PostulacionManager.guardarEstado(this, postulacion.nombre, estado)

        val mensaje = if (estado == "Aprobada") {
            "Tu solicitud de beca ha sido APROBADA"
        } else {
            "Tu solicitud de beca ha sido RECHAZADA. Motivo: $motivo"
        }

        MessageSender(this).sendMessageToWear(mensaje)
        Toast.makeText(this, "Resultado enviado al estudiante", Toast.LENGTH_SHORT).show()

        setResult(RESULT_OK)
        finish()
    }

    private fun mostrarDialogoRechazo() {
        val input = EditText(this)
        AlertDialog.Builder(this)
            .setTitle("Motivo de rechazo")
            .setMessage("Escribe la razón por la que se rechaza la beca:")
            .setView(input)
            .setPositiveButton("Enviar") { _, _ ->
                val motivo = input.text.toString()
                if (motivo.isNotEmpty()) {
                    enviarResultado("Rechazada", motivo)
                } else {
                    Toast.makeText(this, "El motivo es obligatorio", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}