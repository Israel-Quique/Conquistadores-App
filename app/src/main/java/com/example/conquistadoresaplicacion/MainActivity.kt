package com.example.conquistadoresaplicacion

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val LoginButton: Button = findViewById(R.id.btnModificar)
        LoginButton.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@MainActivity, Login::class.java)
            startActivity(intent)
            finish()
        }
        val textView: TextView = findViewById(R.id.Registrar)

        // Agregar un OnClickListener programáticamente
        textView.setOnClickListener {
            val intent = Intent(this, RegistroConquistadores::class.java)
            startActivity(intent)
            finish()
        }
    }

}