package com.example.practica31

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etLoginUsuario: EditText
    private lateinit var etLoginPassword: EditText
    private lateinit var btnIniciarSesion: Button

    private lateinit var cliente: Cliente

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etLoginUsuario = findViewById(R.id.etLoginUsuario)
        etLoginPassword = findViewById(R.id.etLoginPassword)
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion)

        cliente = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(MainActivity.EXTRA_CLIENTE, Cliente::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(MainActivity.EXTRA_CLIENTE)
        } ?: run {
            finish()
            return
        }

        if (savedInstanceState != null) {
            etLoginUsuario.setText(savedInstanceState.getString(KEY_USUARIO).orEmpty())
            etLoginPassword.setText(savedInstanceState.getString(KEY_PASSWORD).orEmpty())
        }

        btnIniciarSesion.setOnClickListener {
            val usuario = etLoginUsuario.text.toString().trim()
            val password = etLoginPassword.text.toString()

            if (usuario == cliente.usuario && password == cliente.password) {
                startActivity(Intent(this, DashActivity::class.java).apply {
                    putExtra(MainActivity.EXTRA_CLIENTE, cliente)
                })
            } else {
                Toast.makeText(this, getString(R.string.error_credenciales), Toast.LENGTH_SHORT).show()
            }
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                AlertDialog.Builder(this@LoginActivity)
                    .setTitle(R.string.titulo_confirmacion)
                    .setMessage(R.string.mensaje_cancelar_login)
                    .setPositiveButton(R.string.si) { _, _ -> finish() }
                    .setNegativeButton(R.string.no, null)
                    .show()
            }
        })
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString(KEY_USUARIO, etLoginUsuario.text.toString())
        outState.putString(KEY_PASSWORD, etLoginPassword.text.toString())
        super.onSaveInstanceState(outState)
    }

    companion object {
        private const val KEY_USUARIO = "key_login_usuario"
        private const val KEY_PASSWORD = "key_login_password"
    }
}

