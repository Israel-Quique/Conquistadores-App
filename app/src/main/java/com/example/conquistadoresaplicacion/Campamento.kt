package com.example.conquistadoresaplicacion

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class Campamento : AppCompatActivity() {
    private lateinit var Bt_Perfil: Button
    private lateinit var Bt_Campamento: Button
    private lateinit var Bt_Especialidades: Button
    private lateinit var Bt_Especialidad: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_campamento)
        Bt_Perfil = findViewById(R.id.Btn_Perfil)
        Bt_Perfil.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Campamento, PerfilActivity::class.java)
            startActivity(intent)
        }
        Bt_Campamento = findViewById(R.id.Btn_Campamentos)
        Bt_Campamento.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Campamento, Campamento::class.java)
            startActivity(intent)
        }
        Bt_Especialidades = findViewById(R.id.Btn_Especialidades)
        Bt_Especialidades.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Campamento, Especialidades::class.java)
            startActivity(intent)
        }
        Bt_Especialidad = findViewById(R.id.Btn_especialidad)
        Bt_Especialidad.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Campamento, Especialidad::class.java)
            startActivity(intent)
        }
    }
}