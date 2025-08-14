package com.example.becas.ui

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.becas.R
import com.example.becas.utils.Constants

class RegisterActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences
    private lateinit var inputNombre: EditText
    private lateinit var inputApellido: EditText
    private lateinit var inputUser: EditText
    private lateinit var inputPass: EditText
    private lateinit var inputPassConfirm: EditText
    private lateinit var btnRegister: Button
    private lateinit var btnBack: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        prefs = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE)

        inputNombre = findViewById(R.id.inputNombre)
        inputApellido = findViewById(R.id.inputApellido)
        inputUser = findViewById(R.id.inputUser)
        inputPass = findViewById(R.id.inputPass)
        inputPassConfirm = findViewById(R.id.inputPassConfirm)
        btnRegister = findViewById(R.id.btnRegister)
        btnBack = findViewById(R.id.btnBack)  // Inicializa el botón back

        btnBack.setOnClickListener {
            finish() // Cierra esta actividad y regresa a la anterior (login)
        }

        btnRegister.setOnClickListener {
            val nombre = inputNombre.text.toString().trim()
            val apellido = inputApellido.text.toString().trim()
            val user = inputUser.text.toString().trim()
            val pass = inputPass.text.toString()
            val passConfirm = inputPassConfirm.text.toString()

            // Validar campos obligatorios
            if (nombre.isEmpty() || apellido.isEmpty() || user.isEmpty() || pass.isEmpty() || passConfirm.isEmpty()) {
                Toast.makeText(this, "Llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar usuario NO tenga números consecutivos
            if (tieneNumerosConsecutivos(user)) {
                Toast.makeText(this, "El usuario no puede contener números consecutivos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar contraseña mínimo 8 caracteres
            if (pass.length < 8) {
                Toast.makeText(this, "La contraseña debe tener al menos 8 caracteres", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar contraseña contiene al menos un carácter especial
            if (!contieneCaracterEspecial(pass)) {
                Toast.makeText(this, "La contraseña debe incluir al menos un carácter especial", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar contraseña NO tenga números consecutivos
            if (tieneNumerosConsecutivos(pass)) {
                Toast.makeText(this, "La contraseña no puede contener números consecutivos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar que contraseñas coincidan
            if (pass != passConfirm) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Guardar en SharedPreferences
            prefs.edit()
                .putString(Constants.KEY_NOMBRE, nombre)
                .putString(Constants.KEY_APELLIDO, apellido)
                .putString(Constants.KEY_USER, user)
                .putString(Constants.KEY_PASS, pass)
                .putString("nombre", "$nombre $apellido") // Para menú lateral
                .putString("correo", user)
                .apply()

            Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()
            finish() // Cierra actividad y vuelve a login
        }
    }

    private fun tieneNumerosConsecutivos(texto: String): Boolean {
        val nums = texto.filter { it.isDigit() }
        for (i in 0 until nums.length - 1) {
            val actual = nums[i].digitToInt()
            val siguiente = nums[i + 1].digitToInt()
            if (siguiente == actual + 1 || siguiente == actual - 1) {
                return true
            }
        }
        return false
    }

    private fun contieneCaracterEspecial(texto: String): Boolean {
        val especialChars = "!@#$%^&*()-_=+[]{}|;:'\",.<>?/`~"
        return texto.any { it in especialChars }
    }
}
