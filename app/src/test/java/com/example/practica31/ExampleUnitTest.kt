package com.example.practica31

import android.os.Parcelable
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun tarea_json_roundTrip_preservaDatos() {
        val tarea = Tarea("Llamar cliente", "Confirmar hora", true)

        val json = tarea.toJson()
        val restaurada = Tarea.fromJson(json)

        assertEquals(tarea, restaurada)
    }

    @Test
    fun tarea_lista_json_roundTrip_preservaCantidad() {
        val tareas = listOf(
            Tarea("T1", "D1"),
            Tarea("T2", "D2", true)
        )

        val json = Tarea.listToJson(tareas)
        val restauradas = Tarea.listFromJson(json)

        assertEquals(2, restauradas.size)
        assertEquals(tareas, restauradas)
    }

    @Test
    fun cliente_implementa_parcelable() {
        assertTrue(Parcelable::class.java.isAssignableFrom(Cliente::class.java))
    }
}