package com.example.practica31

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etUsuario: EditText
    private lateinit var etPassword: EditText
    private lateinit var tvAyudaPassword: TextView
    private lateinit var ivFoto: ImageView
    private lateinit var btnRegistrar: Button

    private var fotoUri: Uri? = null

    private val imagePickerLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            fotoUri = it
            ivFoto.setImageURI(it)
            validarFormulario()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNombre = findViewById(R.id.etNombre)
        etUsuario = findViewById(R.id.etUsuario)
        etPassword = findViewById(R.id.etPassword)
        tvAyudaPassword = findViewById(R.id.tvAyudaPassword)
        ivFoto = findViewById(R.id.ivFoto)
        btnRegistrar = findViewById(R.id.btnRegistrar)

        btnRegistrar.isEnabled = false

        ivFoto.setOnClickListener {
            imagePickerLauncher.launch("image/*")
        }

        ivFoto.setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> view.alpha = 0.2f
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> view.alpha = 1.0f
            }
            false
        }

        etPassword.onFocusChangeListener = View.OnFocusChangeListener { _, hasFocus ->
            tvAyudaPassword.visibility = if (hasFocus) View.VISIBLE else View.GONE
        }

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit

            override fun afterTextChanged(s: Editable?) {
                validarFormulario()
            }
        }

        etNombre.addTextChangedListener(watcher)
        etUsuario.addTextChangedListener(watcher)
        etPassword.addTextChangedListener(watcher)

        btnRegistrar.setOnClickListener {
            val cliente = Cliente(
                nombre = etNombre.text.toString().trim(),
                usuario = etUsuario.text.toString().trim(),
                password = etPassword.text.toString(),
                fotoUri = fotoUri?.toString().orEmpty()
            )

            startActivity(Intent(this, LoginActivity::class.java).apply {
                putExtra(EXTRA_CLIENTE, cliente)
            })
        }
    }

    private fun validarFormulario() {
        val nombre = etNombre.text.toString().trim()
        val usuario = etUsuario.text.toString().trim()
        val password = etPassword.text.toString()
        val passwordValido = password.length > 5 && password.any { it.isDigit() }

        btnRegistrar.isEnabled = nombre.isNotEmpty() && usuario.isNotEmpty() && passwordValido
    }

    companion object {
        const val EXTRA_CLIENTE = "extra_cliente"
    }
}