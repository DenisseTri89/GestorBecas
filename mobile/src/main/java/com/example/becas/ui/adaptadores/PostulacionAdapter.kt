package com.example.becas.ui.adaptadores

import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.becas.data.Postulacion
import android.view.LayoutInflater
import android.graphics.Color
import com.example.becas.R


class PostulacionAdapter(
    private val lista: List<Postulacion>,
    private val onItemClick: (Postulacion) -> Unit
) : RecyclerView.Adapter<PostulacionAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtNombre: TextView = view.findViewById(R.id.txtNombre)
        val txtCarrera: TextView = view.findViewById(R.id.txtCarrera)
        val txtTipoBeca: TextView = view.findViewById(R.id.txtTipoBeca)
        val txtEstado: TextView = view.findViewById(R.id.txtEstado)

        init {
            view.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(lista[position])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.postulacion_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        holder.txtNombre.text = item.nombre
        holder.txtCarrera.text = "Carrera: ${item.carrera}"
        holder.txtTipoBeca.text = "Tipo de Beca: ${item.tipoBeca}"

        holder.txtEstado.text = "Estado: ${item.estado}"
        holder.txtEstado.setTextColor(
            when (item.estado.lowercase()) {
                "aprobada" -> Color.parseColor("#008f39") // verde
                "rechazada" -> Color.RED
                else -> Color.parseColor("#FF6600") // naranja para "Pendiente"
            }
        )
    }

    override fun getItemCount(): Int = lista.size
}