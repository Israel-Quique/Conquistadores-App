package com.example.conquistadoresaplicacion

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class Especialidad : AppCompatActivity() {

    private lateinit var Bt_Perfil: Button
    private lateinit var Bt_Campamento: Button
    private lateinit var Bt_Especialidades: Button
    private lateinit var Bt_Especialidad: Button
    private lateinit var listarespecialidad: ListView
    private lateinit var reference: DatabaseReference
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_especialidad)

        Bt_Perfil = findViewById(R.id.Btn_Perfil)
        Bt_Campamento = findViewById(R.id.Btn_Campamentos)
        Bt_Especialidades = findViewById(R.id.Btn_Especialidades)
        Bt_Especialidad = findViewById(R.id.Btn_especialidad)
        listarespecialidad = findViewById(R.id.ListaEspecialidades)

        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: ""
        Toast.makeText(this, "UserId: $userId", Toast.LENGTH_SHORT).show()

        val database = FirebaseDatabase.getInstance()
        reference = database.reference.child("puntajes")

        setupListView(userId)

        Bt_Perfil.setOnClickListener { startIntent(PerfilActivity::class.java) }
        Bt_Campamento.setOnClickListener { startIntent(Campamento::class.java) }
        Bt_Especialidades.setOnClickListener { startIntent(Especialidades::class.java) }
        Bt_Especialidad.setOnClickListener { startIntent(Especialidad::class.java) }
    }

    private fun setupListView(userId: String) {
        val resultList = ArrayList<ListItem>()

        reference.orderByChild("id_usuario").equalTo(userId)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    for (usuarioSnapshot in dataSnapshot.children) {
                        val especialidadesList = usuarioSnapshot.child("especialidad").value.toString()
                        val puntajeList = usuarioSnapshot.child("puntaje").value.toString()

                        // Asociar imagen a la especialidad
                        val imagenResId = obtenerImagenPorEspecialidad(especialidadesList)

                        resultList.add(ListItem("$especialidadesList, Puntaje: $puntajeList", imagenResId))
                    }

                    if (resultList.isEmpty()) {
                        // Manejar caso sin resultados
                        resultList.add(ListItem("No hay resultados para este usuario", R.drawable.conquistadoresicono))
                    }

                    val adapter = CustomAdapter(this@Especialidad, resultList)
                    listarespecialidad.adapter = adapter
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    handleDatabaseError(databaseError)
                }
            })
    }

    private fun obtenerImagenPorEspecialidad(especialidad: String): Int {
        return when (especialidad) {
            "Especialidad de alivio del hambre" -> R.drawable.aliviodelhambre
            // Agrega más casos según las especialidades disponibles
            else -> R.drawable.conquistadoresicono // Imagen por defecto si no se encuentra la especialidad
        }
    }


    private fun handleDatabaseError(databaseError: DatabaseError) {
        Log.e("EspecialidadActivity", "Error en la base de datos: ${databaseError.message}")
        Toast.makeText(this@Especialidad, "Error en la base de datos: ${databaseError.message}", Toast.LENGTH_SHORT).show()
    }

    private fun startIntent(activityClass: Class<*>) {
        val intent = Intent(this@Especialidad, activityClass)
        startActivity(intent)
    }
}
data class ListItem(val texto: String, val imagenResId: Int)
