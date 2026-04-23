package com.example.practica31

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class Tarea(
    val titulo: String,
    val descripcion: String,
    var isCompleta: Boolean = false
) {
    fun toJson(): String = gson.toJson(this)

    companion object {
        private val gson = Gson()

        fun fromJson(json: String): Tarea = gson.fromJson(json, Tarea::class.java)

        fun listToJson(tareas: List<Tarea>): String = gson.toJson(tareas)

        fun listFromJson(json: String): MutableList<Tarea> {
            val tipoLista = object : TypeToken<MutableList<Tarea>>() {}.type
            return gson.fromJson<MutableList<Tarea>>(json, tipoLista) ?: mutableListOf()
        }
    }
}
