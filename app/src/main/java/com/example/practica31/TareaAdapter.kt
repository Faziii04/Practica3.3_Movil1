package com.example.practica31

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TareaAdapter(
    private val tareas: MutableList<Tarea>,
    private val onLongPressToDrag: (View, Int) -> Unit
) : RecyclerView.Adapter<TareaAdapter.TareaViewHolder>() {

    class TareaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val container: View = view.findViewById(R.id.itemContainer)
        val tvTitulo: TextView = view.findViewById(R.id.tvTitulo)
        val tvDescripcion: TextView = view.findViewById(R.id.tvDescripcion)
        val cbCompleta: CheckBox = view.findViewById(R.id.cbCompleta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TareaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tarea, parent, false)
        return TareaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TareaViewHolder, position: Int) {
        val tarea = tareas[position]

        holder.tvTitulo.text = tarea.titulo
        holder.tvDescripcion.text = tarea.descripcion

        holder.cbCompleta.setOnCheckedChangeListener(null)
        holder.cbCompleta.isChecked = tarea.isCompleta
        actualizarEstilo(holder, tarea.isCompleta)

        holder.cbCompleta.setOnCheckedChangeListener { _, isChecked ->
            tarea.isCompleta = isChecked
            actualizarEstilo(holder, isChecked)
        }

        holder.itemView.setOnLongClickListener {
            val adapterPosition = holder.bindingAdapterPosition
            if (adapterPosition != RecyclerView.NO_POSITION) {
                onLongPressToDrag(holder.itemView, adapterPosition)
            }
            true
        }
    }

    override fun getItemCount(): Int = tareas.size

    fun removeAt(position: Int) {
        if (position in tareas.indices) {
            tareas.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    private fun actualizarEstilo(holder: TareaViewHolder, completa: Boolean) {
        if (completa) {
            holder.tvTitulo.paintFlags = holder.tvTitulo.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.tvDescripcion.paintFlags = holder.tvDescripcion.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.container.setBackgroundColor(0xFFE0E0E0.toInt())
        } else {
            holder.tvTitulo.paintFlags = holder.tvTitulo.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.tvDescripcion.paintFlags = holder.tvDescripcion.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.container.setBackgroundColor(0xFFFFFFFF.toInt())
        }
    }
}

