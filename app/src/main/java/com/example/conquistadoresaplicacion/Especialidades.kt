package com.example.conquistadoresaplicacion

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import com.google.firebase.database.FirebaseDatabase

class Especialidades : AppCompatActivity() {
    private lateinit var Bt_Perfil: Button
    private lateinit var Bt_Campamento: Button
    private lateinit var Bt_Especialidades: Button
    private lateinit var Bt_Especialidad: Button
    private lateinit var adr: Button
    private lateinit var ahm: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_especialidades)
        val userId = intent.getStringExtra("userId")
        val ID = userId
        // Mostrar un Toast con el userId
        Toast.makeText(this, "UserId: $userId", Toast.LENGTH_SHORT).show()
        adr = findViewById(R.id.butADR)
        adr.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Especialidades, RDA::class.java)
            intent.putExtra("userId", userId)
            startActivity(intent)
            finish()
        }

        Bt_Perfil = findViewById(R.id.Btn_Perfil)
        Bt_Perfil.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Especialidades, PerfilActivity::class.java)
            startActivity(intent)
        }
        Bt_Campamento = findViewById(R.id.Btn_Campamentos)
        Bt_Campamento.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Especialidades, Campamento::class.java)
            startActivity(intent)
        }
        Bt_Especialidades = findViewById(R.id.Btn_Especialidades)
        Bt_Especialidades.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Especialidades, Especialidades::class.java)
            startActivity(intent)
        }
        Bt_Especialidad = findViewById(R.id.Btn_especialidad)
        Bt_Especialidad.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Especialidades, Especialidad::class.java)
            startActivity(intent)
        }
    }
}