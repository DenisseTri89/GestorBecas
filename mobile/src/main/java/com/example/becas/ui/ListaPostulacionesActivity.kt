package com.example.becas.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.becas.R
import com.example.becas.data.Postulacion
import com.example.becas.data.PostulacionProvider
import com.example.becas.ui.adaptadores.PostulacionAdapter

class ListaPostulacionesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PostulacionAdapter
    private var tipoBeca: String= ""

    private val REQUEST_DETALLE = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_postulaciones)

        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbarLista)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        recyclerView = findViewById(R.id.recyclerListaPostulaciones)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Obtener el tipo de beca desde el Intent
        val tipoBeca = intent.getStringExtra("tipo_beca") ?: ""

        // Cambiar título toolbar según tipo de beca
        supportActionBar?.title = "Solicitudes de $tipoBeca"

        // Filtrar postulaciones por tipo de beca
        val listaFiltrada: List<Postulacion> = PostulacionProvider.obtenerPostulaciones(this)
            .filter { it.tipoBeca == tipoBeca }

        // Configurar adapter con la lista filtrada
        adapter = PostulacionAdapter(listaFiltrada) { seleccionada ->
            val intent = Intent(this, DetallePostulacionActivity::class.java)
            intent.putExtra("postulacion_nombre", seleccionada.nombre)
            startActivity(intent)
        }

        recyclerView.adapter = adapter
    }

    private fun cargarLista() {
        val listaFiltrada: List<Postulacion> = PostulacionProvider.obtenerPostulaciones(this)
            .filter { it.tipoBeca == tipoBeca }

        adapter = PostulacionAdapter(listaFiltrada) { seleccionada ->
            val intent = Intent(this, DetallePostulacionActivity::class.java)
            intent.putExtra("postulacion_nombre", seleccionada.nombre)
            startActivityForResult(intent, REQUEST_DETALLE)
        }
        recyclerView.adapter = adapter
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_DETALLE && resultCode == RESULT_OK) {
            // Recarga la lista para mostrar los estados actualizados
            cargarLista()
        }
    }

    // Habilitar botón back en toolbar para cerrar la actividad
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    override fun onResume() {
        super.onResume()
        recyclerView.adapter?.notifyDataSetChanged() // Refresca vista al volver
    }
}
