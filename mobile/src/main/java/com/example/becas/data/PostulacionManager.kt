package com.example.becas.data

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object PostulacionManager {
    private const val PREF_NAME = "PostulacionesPrefs"
    private const val KEY_ESTADOS = "EstadosPostulaciones"

    fun guardarEstado(context: Context, nombre: String, nuevoEstado: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_ESTADOS, "{}")
        val map: MutableMap<String, String> = Gson().fromJson(json, object : TypeToken<MutableMap<String, String>>() {}.type)
        map[nombre] = nuevoEstado
        prefs.edit().putString(KEY_ESTADOS, Gson().toJson(map)).apply()
    }

    fun obtenerEstado(context: Context, nombre: String): String {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_ESTADOS, "{}")
        val map: Map<String, String> = Gson().fromJson(json, object : TypeToken<Map<String, String>>() {}.type)
        return map[nombre] ?: "Pendiente"
    }
}
