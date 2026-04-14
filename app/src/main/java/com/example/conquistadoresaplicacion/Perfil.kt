package com.example.perfil

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.conquistadoresaplicacion.R
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

class PerfilActivity : AppCompatActivity() {
    private lateinit var database: FirebaseDatabase
    private lateinit var Nombre: TextView
    private lateinit var ApellidoP: TextView
    private lateinit var ApellidoM: TextView
    private lateinit var Club: TextView
    private lateinit var Edad: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)
        database = FirebaseDatabase.getInstance()
        Nombre = findViewById(R.id.txt_Nombre)
        ApellidoP = findViewById(R.id.txt_apellidopaterno)
        ApellidoM = findViewById(R.id.txt_apellidoMaterno)
        Club = findViewById(R.id.Txt_club)
        Edad = findViewById(R.id.txt_edad)
        val userId = intent.getStringExtra("userId")

        if (userId != null) {
            // Obtén una referencia a la base de datos
            val usuariosRef: DatabaseReference = database.getReference("users")

            // Realiza la consulta por UID
            usuariosRef.child(userId).addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        // Obtiene los datos del usuario
                        val nombre: String? = snapshot.child("nombre").getValue(String::class.java)
                        val apellidop: String? = snapshot.child("apellidoPaterno").getValue(String::class.java)
                        val apellidom: String? = snapshot.child("apellidoMaterno").getValue(String::class.java)
                        val club: String? = snapshot.child("club").getValue(String::class.java)
                        val fechaNacimientoString: String? = snapshot.child("fechaNacimiento").getValue(String::class.java)

                        // Crear un formato de fecha para parsear la fecha de nacimiento
                        val formatoFecha = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

                        try {
                            // Convertir la cadena de fecha de nacimiento a un objeto Date
                            val fechaNacimientoDate: Date = formatoFecha.parse(fechaNacimientoString)

                            // Obtener la fecha actual
                            val fechaActual = Calendar.getInstance().time

                            // Calcular la diferencia en milisegundos
                            val diferenciaEnMillis = fechaActual.time - fechaNacimientoDate.time

                            // Convertir la diferencia a años
                            val diferenciaEnAnios = TimeUnit.MILLISECONDS.toDays(diferenciaEnMillis) / 365

                            // Mostrar la edad en la interfaz de usuario
                            Edad.text = "$diferenciaEnAnios años"
                        } catch (e: ParseException) {
                            // Manejar la excepción si hay un problema al parsear la fecha
                            Edad.text = "Error al calcular la edad"
                        }
                        Nombre.text = nombre
                        ApellidoP.text = apellidop
                        ApellidoM.text = apellidom
                        Club.text = club

                        //mostrarToast("Nombre: $nombre\nApellido: $apellido")
                    } else {
                        mostrarToast("No se encontró ningún usuario con el UID proporcionado")
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    mostrarToast("Error al obtener los datos del usuario: $error")
                }
            })
        } else {
            mostrarToast("No se proporcionó ningún UID")
        }
    }

    private fun mostrarToast(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}