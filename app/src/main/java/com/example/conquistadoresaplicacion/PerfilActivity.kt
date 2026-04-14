package com.example.conquistadoresaplicacion

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

class PerfilActivity : AppCompatActivity() {
    private lateinit var database: FirebaseDatabase
    private lateinit var Nombre: TextView
    private lateinit var ApellidoP: TextView
    private lateinit var ApellidoM: TextView
    private lateinit var Club: TextView
    private lateinit var Edad: TextView
    private lateinit var Bt_Perfil: Button
    private lateinit var Bt_Campamento: Button
    private lateinit var Bt_Especialidades: Button
    private lateinit var Bt_Especialidad: Button
    private lateinit var Bt_Editar: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil2)
        val userId = intent.getStringExtra("userId")
        val ID = userId
        database = FirebaseDatabase.getInstance()
        Nombre = findViewById(R.id.txt_Nombre)
        ApellidoP = findViewById(R.id.txt_apellidopaterno)
        ApellidoM = findViewById(R.id.txt_apellidoMaterno)
        Club = findViewById(R.id.Txt_club)
        Edad = findViewById(R.id.txt_edad)

        Bt_Editar = findViewById(R.id.Bt_editar)
        Bt_Editar.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@PerfilActivity, Modificar::class.java)
            intent.putExtra("userId", userId)
            startActivity(intent)
            finish()

        }

        Bt_Perfil = findViewById(R.id.Btn_Perfil)
        Bt_Perfil.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@PerfilActivity, PerfilActivity::class.java)
            intent.putExtra("userId", userId)
            startActivity(intent)
            finish()
        }
        Bt_Campamento = findViewById(R.id.Btn_Campamentos)
        Bt_Campamento.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@PerfilActivity, Campamento::class.java)
            intent.putExtra("userId", userId)
            startActivity(intent)
            finish()
        }
        Bt_Especialidades = findViewById(R.id.Btn_Especialidades)
        Bt_Especialidades.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@PerfilActivity, Especialidades::class.java)
            intent.putExtra("userId", userId)
            startActivity(intent)
            finish()
        }
        Bt_Especialidad = findViewById(R.id.Btn_especialidad)
        Bt_Especialidad.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@PerfilActivity, Especialidad::class.java)
            intent.putExtra("userId", userId)
            startActivity(intent)
            finish()
        }

        if (ID != null) {
            // Obtén una referencia a la base de datos
            val usuariosRef: DatabaseReference = database.getReference("users")

            // Realiza la consulta por UID
            usuariosRef.child(ID).addListenerForSingleValueEvent(object : ValueEventListener {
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