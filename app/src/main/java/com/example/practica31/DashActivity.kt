package com.example.practica31

import android.content.ClipData
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.DragEvent
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DashActivity : AppCompatActivity() {

    private lateinit var ivCliente: ImageView
    private lateinit var ivBasurero: ImageView
    private lateinit var rvTareas: RecyclerView

    private lateinit var cliente: Cliente
    private lateinit var adapter: TareaAdapter

    private var toastMostrado = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dash)

        ivCliente = findViewById(R.id.ivClienteDash)
        ivBasurero = findViewById(R.id.ivBasurero)
        rvTareas = findViewById(R.id.rvTareas)

        cliente = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(MainActivity.EXTRA_CLIENTE, Cliente::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(MainActivity.EXTRA_CLIENTE)
        } ?: run {
            finish()
            return
        }

        if (cliente.fotoUri.isNotBlank()) {
            ivCliente.setImageURI(Uri.parse(cliente.fotoUri))
        }

        ivCliente.setOnLongClickListener {
            val mensaje = getString(R.string.toast_cliente_datos, cliente.nombre, cliente.usuario)
            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
            true
        }

        val tareas = mutableListOf(
            Tarea("Llamar cliente", "Confirmar la hora de la reunion"),
            Tarea("Enviar propuesta", "Adjuntar la cotizacion actualizada"),
            Tarea("Revisar pagos", "Validar transferencias pendientes"),
            Tarea("Actualizar CRM", "Registrar seguimiento semanal"),
            Tarea("Preparar informe", "Agregar resumen para la junta")
        )

        val tareasJson = Tarea.listToJson(tareas)
        val tareasDesdeJson = Tarea.listFromJson(tareasJson)
        Log.d("DashActivity", "Tareas JSON: $tareasJson")
        Log.d("DashActivity", "Tareas restauradas: ${tareasDesdeJson.size}")

        adapter = TareaAdapter(tareas) { view, position ->
            val clipData = ClipData.newPlainText("task_position", position.toString())
            view.startDragAndDrop(clipData, View.DragShadowBuilder(view), position, 0)
        }

        rvTareas.layoutManager = LinearLayoutManager(this)
        rvTareas.adapter = adapter

        rvTareas.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                if (dy > 0 && !recyclerView.canScrollVertically(1) && !toastMostrado) {
                    Toast.makeText(
                        this@DashActivity,
                        R.string.no_hay_mas_tareas,
                        Toast.LENGTH_SHORT
                    ).show()
                    toastMostrado = true
                } else if (recyclerView.canScrollVertically(1)) {
                    toastMostrado = false
                }
            }
        })

        ivBasurero.setOnDragListener { target, event ->
            when (event.action) {
                DragEvent.ACTION_DRAG_STARTED -> true
                DragEvent.ACTION_DRAG_ENTERED -> {
                    target.scaleX = 1.2f
                    target.scaleY = 1.2f
                    target.setBackgroundColor(Color.parseColor("#33FF0000"))
                    true
                }
                DragEvent.ACTION_DRAG_EXITED -> {
                    target.scaleX = 1.0f
                    target.scaleY = 1.0f
                    target.setBackgroundColor(Color.TRANSPARENT)
                    true
                }
                DragEvent.ACTION_DROP -> {
                    target.scaleX = 1.0f
                    target.scaleY = 1.0f
                    target.setBackgroundColor(Color.TRANSPARENT)
                    val position = event.localState as? Int ?: return@setOnDragListener false
                    adapter.removeAt(position)
                    Toast.makeText(this, R.string.tarea_eliminada, Toast.LENGTH_SHORT).show()
                    true
                }
                DragEvent.ACTION_DRAG_ENDED -> {
                    target.scaleX = 1.0f
                    target.scaleY = 1.0f
                    target.setBackgroundColor(Color.TRANSPARENT)
                    true
                }
                else -> false
            }
        }
    }
}
