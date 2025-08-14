package com.example.becas.ui

import android.os.Bundle
import android.text.InputType
import android.util.Patterns
import com.example.becas.R
import android.widget.*
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.becas.utils.Constants

class PerfilActivity : AppCompatActivity() {

    private lateinit var txtUsuario: TextView
    private lateinit var txtCorreo: TextView
    private lateinit var txtContrasena: TextView
    private lateinit var btnCambiarCorreo: Button
    private lateinit var btnCambiarContrasena: Button


    private val prefs by lazy { getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        val toolbar: Toolbar = findViewById(R.id.toolbarPerfil)
        setSupportActionBar(toolbar)
        supportActionBar?.apply {
            title = "Perfil"
            setDisplayHomeAsUpEnabled(true)
        }

        txtUsuario = findViewById(R.id.txtUsuario)
        txtCorreo = findViewById(R.id.txtCorreo)
        txtContrasena = findViewById(R.id.txtContrasena)
        btnCambiarCorreo = findViewById(R.id.btnCambiarCorreo)
        btnCambiarContrasena = findViewById(R.id.btnCambiarContrasena)

        cargarDatosEnPantalla()

        btnCambiarCorreo.setOnClickListener { mostrarDialogoCambiarCorreo() }
        btnCambiarContrasena.setOnClickListener { mostrarDialogoCambiarContrasena() }
    }

    private fun cargarDatosEnPantalla() {
        val nombre = prefs.getString(Constants.KEY_NOMBRE, "Sin nombre")
        val apellido = prefs.getString(Constants.KEY_APELLIDO, "")
        val correo = prefs.getString(Constants.KEY_USER, "Sin correo")
        val pass = prefs.getString(Constants.KEY_PASS, "")

        txtUsuario.text = "Nombre: $nombre $apellido"
        txtCorreo.text = "Correo: $correo"
        txtContrasena.text = "Contraseña: ${if (pass.isNullOrEmpty()) "************" else "*".repeat(pass.length)}"
    }

    private fun mostrarDialogoCambiarCorreo() {
        val input = EditText(this).apply {
            inputType = InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            setText(prefs.getString(Constants.KEY_USER, ""))
            setSelection(text.length)
        }

        AlertDialog.Builder(this)
            .setTitle("Cambiar correo")
            .setView(input)
            .setPositiveButton("Guardar") { dialog, _ ->
                val nuevoCorreo = input.text.toString().trim()
                if (Patterns.EMAIL_ADDRESS.matcher(nuevoCorreo).matches()) {
                    prefs.edit().putString(Constants.KEY_USER, nuevoCorreo).apply()
                    txtCorreo.text = "Correo: $nuevoCorreo"
                    Toast.makeText(this, "Correo actualizado", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Correo no válido", Toast.LENGTH_SHORT).show()
                }
                dialog.dismiss()
            }
            .setNegativeButton("Cancelar") { dialog, _ ->dialog.cancel() }
            .show()
    }

    private fun mostrarDialogoCambiarContrasena() {
        val input = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            hint = "Nueva contraseña (mínimo 6 caracteres)"
        }

        AlertDialog.Builder(this)
            .setTitle("Cambiar contraseña")
            .setView(input)
            .setPositiveButton("Guardar") { dialog, _ ->
                val nuevaPass = input.text.toString()
                if (nuevaPass.length >= 6) {
                    prefs.edit().putString(Constants.KEY_PASS, nuevaPass).apply()
                    txtContrasena.text = "Contraseña: ${"*".repeat(nuevaPass.length)}"
                    Toast.makeText(this, "Contraseña actualizada", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show()
                }
                dialog.dismiss()
            }

            .setNegativeButton("Cancelar") { dialog, _ -> dialog.cancel()}
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}