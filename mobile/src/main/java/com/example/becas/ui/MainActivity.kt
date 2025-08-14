package com.example.becas.ui

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.becas.R
import com.example.becas.data.PostulacionProvider
import com.example.becas.ui.adaptadores.PostulacionAdapter
import com.example.becas.utils.Constants
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toggle: ActionBarDrawerToggle
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Toolbar
        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // DrawerLayout y NavigationView
        drawerLayout = findViewById(R.id.drawerLayout)
        navigationView = findViewById(R.id.navigationView)

        toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Configurar el NavigationView
        navigationView.setNavigationItemSelectedListener(this)

        // Mostrar nombre en el header
        val headerView = navigationView.getHeaderView(0)
        val tvNombreUsuario = headerView.findViewById<TextView>(R.id.tvNombreUsuario)
        val tvCorreoUsuario = headerView.findViewById<TextView>(R.id.tvCorreoUsuario)

        val prefs = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE)
        val nombre = prefs.getString("nombre", "Usuario")

        tvNombreUsuario.text = nombre
        tvCorreoUsuario.visibility = android.view.View.GONE // Oculta el correo

        // Obtener lista postulaciones
        val listaPostulaciones = PostulacionProvider.obtenerPostulaciones(this)

        // Mostrar conteos en cards
        findViewById<TextView>(R.id.tvAcademicaCount).text = "${listaPostulaciones.count { it.tipoBeca == "Académica" }} solicitudes"
        findViewById<TextView>(R.id.tvExcelenciaCount).text = "${listaPostulaciones.count { it.tipoBeca == "Excelencia" }} solicitudes"
        findViewById<TextView>(R.id.tvSocioeconomicaCount).text = "${listaPostulaciones.count { it.tipoBeca == "Asistencia Socioeconómica" }} solicitudes"

        // Configurar clicks en cards
        findViewById<CardView>(R.id.cardAcademica).setOnClickListener {
            abrirListadoPorTipo("Académica")
        }

        findViewById<CardView>(R.id.cardExcelencia).setOnClickListener {
            abrirListadoPorTipo("Excelencia")
        }

        findViewById<CardView>(R.id.cardSocioeconomica).setOnClickListener {
            abrirListadoPorTipo("Asistencia Socioeconómica")
        }
    }

    private fun abrirListadoPorTipo(tipoBeca: String) {
        val intent = Intent(this, ListaPostulacionesActivity::class.java)
        intent.putExtra("tipo_beca", tipoBeca)
        startActivity(intent)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menu_perfil -> {
                startActivity(Intent(this, PerfilActivity::class.java))
            }
            R.id.menu_historial -> {
                startActivity(Intent(this, HistorialActivity::class.java))
            }
            R.id.menu_logout -> {
                finishAffinity() // Cierra la sesión y todas las actividades
            }
        }
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    override fun onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}
