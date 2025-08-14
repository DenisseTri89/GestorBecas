package com.example.becas.data

import android.content.Context
import android.content.SharedPreferences

object PostulacionProvider {
    fun obtenerPostulaciones(context: Context): List<Postulacion> {
        return listOf(
            Postulacion(
                nombre = "Juan Pérez",
                tipoBeca = "Académica",
                carrera = "TIC´s",
                estado = PostulacionManager.obtenerEstado(context, "Juan Pérez"),
                requisitos = mutableMapOf(
                    "Expediente completo y sin observaciones" to true,
                    "Sin adeudos" to true,
                    "Pago de seguro contra accidentes realizado" to true,
                    "No cuenta con otra beca vigente" to false,
                    "No es candidato a beca externa" to true,
                    "Promedio mínimo de 9.0 en cuatrimestre enero-abril 2025" to false,
                    "Estudiante regular inscrito en enero-abril 2025" to true,
                    "Titulado en TSU (si cursa Ingeniería o Licenciatura)" to true
                )
            ),
            Postulacion(
                nombre = "María López",
                tipoBeca = "Excelencia",
                carrera = "Diseño Textil",
                estado = PostulacionManager.obtenerEstado(context, "María López"),
                requisitos = mutableMapOf(
                    "Expediente completo y sin observaciones" to true,
                    "Sin adeudos" to true,
                    "Pago de seguro contra accidentes realizado" to true,
                    "No cuenta con otra beca vigente" to true,
                    "Promedio general de 10.0 hasta cuatrimestre enero-abril 2025" to true,
                    "Estudiante regular inscrito en enero-abril 2025" to true,
                    "Titulado en TSU (si cursa Ingeniería o Licenciatura)" to true
                )
            ),
            Postulacion(
                nombre = "Carlos Ramírez",
                tipoBeca = "Asistencia Socioeconómica",
                carrera = "Contaduría",
                estado = PostulacionManager.obtenerEstado(context, "Carlos Ramírez"),
                requisitos = mutableMapOf(
                    "Expediente completo y sin observaciones" to true,
                    "Sin adeudos" to false,
                    "Pago de seguro contra accidentes realizado" to true,
                    "No cuenta con otra beca vigente" to true,
                    "Estudiante regular inscrito en enero-abril 2024" to true,
                    "Titulado en TSU (si cursa Ingeniería o Licenciatura)" to false,
                    "Comprobante de ingresos oficial reciente (≤ 30 días)" to true
                )
            )
        )
    }

    fun obtenerPostulacionPorNombre(context: Context, nombre: String): Postulacion? {
        return obtenerPostulaciones(context).find { it.nombre == nombre }
    }
}
