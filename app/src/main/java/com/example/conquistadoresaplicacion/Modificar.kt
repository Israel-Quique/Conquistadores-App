package com.example.conquistadoresaplicacion

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.text.SimpleDateFormat
import java.util.*

class Modificar : AppCompatActivity() {
    private lateinit var database: FirebaseDatabase
    private lateinit var Modificar: Button
    private lateinit var auth: FirebaseAuth
    private lateinit var Nombre: EditText
    private lateinit var ApellidoP: EditText
    private lateinit var ApellidoM: EditText
    private lateinit var NombreDirector: EditText
    private lateinit var Usuario: EditText
    private lateinit var Password: EditText
    private lateinit var Iglesias: Spinner
    private lateinit var Fechanacimiento: EditText
    private lateinit var Club: TextView
    private lateinit var iglesiasAdapter: ArrayAdapter<String>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_modificar)
        configurarSpinner()
        val userId = intent.getStringExtra("userId")
        val ID = userId
        database = FirebaseDatabase.getInstance()

        // Mostrar un Toast con el userId
        Toast.makeText(this, "UserId: $userId", Toast.LENGTH_SHORT).show()

        Modificar = findViewById(R.id.btnModificar)
        Modificar.setOnClickListener {
            val iglesiaSeleccionada = Iglesias.selectedItem.toString()

            if (iglesiaSeleccionada == "Selecciona tu iglesia") {
                Toast.makeText(this, "Por favor selecciona una iglesia", Toast.LENGTH_SHORT).show()
            } else {
                // Muestra el club seleccionado al presionar el botón de registro
                mostrarClubSeleccionado()

                // Luego, realiza el registro del usuario
                ModificarUser()
                val intent = Intent(this@Modificar, PerfilActivity::class.java)
                Toast.makeText(this, userId, Toast.LENGTH_SHORT).show() 
                intent.putExtra("userId", userId)
                startActivity(intent)
                finish()
            }
        }

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        Nombre = findViewById(R.id.TextNombre)
        ApellidoP = findViewById(R.id.TextApaterno)
        ApellidoM = findViewById(R.id.TextAmaterno)
        Iglesias = findViewById(R.id.Iglesia)
        Fechanacimiento = findViewById(R.id.FechaNacimiento)
        NombreDirector = findViewById(R.id.NombreDirector)
        Club = findViewById(R.id.ClubView)
        Usuario = findViewById(R.id.TextUsuario)
        Password = findViewById(R.id.TextPassword)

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
                        val nombreDirector: String? = snapshot.child("nombreDirector").getValue(String::class.java)
                        val usuario: String? = snapshot.child("usuario").getValue(String::class.java)
                        val contraseña: String? = snapshot.child("password").getValue(String::class.java)
                        val club: String? = snapshot.child("club").getValue(String::class.java)
                        val fechaNacimientoString: String? = snapshot.child("fechaNacimiento").getValue(String::class.java)
                        val iglesia: String? = snapshot.child("iglesia").getValue(String::class.java)
                        // Muestra la información del usuario en los EditText y TextView correspondientes
                        Nombre.text = Editable.Factory.getInstance().newEditable(nombre)
                        ApellidoP.text = Editable.Factory.getInstance().newEditable(apellidop)
                        ApellidoM.text = Editable.Factory.getInstance().newEditable(apellidom)
                        Club.text = club
                        Fechanacimiento.text = Editable.Factory.getInstance().newEditable(fechaNacimientoString)
                        NombreDirector.text = Editable.Factory.getInstance().newEditable(nombreDirector)
                        Usuario.text = Editable.Factory.getInstance().newEditable(usuario)
                        Password.text = Editable.Factory.getInstance().newEditable(contraseña)
                        // Llena el Spinner con datos de ejemplo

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

    private fun mostrarClubSeleccionado() {
        val clubTextView: TextView = findViewById(R.id.ClubView)

        // Llama a la función para buscar el club y actualizar el TextView
        buscarclub()

        // Muestra el club seleccionado en un diálogo, mensaje o donde desees
        val iglesiaSeleccionada = Iglesias.selectedItem.toString()
        val mensaje = "Club seleccionado para $iglesiaSeleccionada: ${clubTextView.text}"
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
    fun buscarclub() {
        val clubSeleccionado = Iglesias.selectedItem.toString()
        val clubTextView: TextView = findViewById(R.id.ClubView)

        if (clubSeleccionado == "I.A.L.A.") {
            clubTextView.text = "I.A.L.A."
        } else if (clubSeleccionado == "San Pedro") {
            clubTextView.text = "Mefat"
        } else if (clubSeleccionado == "Congregacion Vida y salud") {
            clubTextView.text = "El Roy"
        } else if (clubSeleccionado == "Niño Jesus") {
            clubTextView.text = "Zabdiel"
        } else if (clubSeleccionado == "Selecciona tu iglesia") {
            clubTextView.text = "Selecciona una iglesia"
        }
    }
    private fun configurarSpinner() {
        val iglesias = arrayOf("Selecciona tu iglesia", "I.A.L.A.", "San Pedro", "Congregacion Vida y salud", "Niño Jesus")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, iglesias)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        val spinner: Spinner = findViewById(R.id.Iglesia)
        spinner.adapter = adapter

        // Agrega un listener al Spinner para detectar cambios de selección
        spinner.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parentView: AdapterView<*>, selectedItemView: View?, position: Int, id: Long) {
                // Llama a la función para buscar el club y actualizar el TextView
                buscarclub()
            }

            override fun onNothingSelected(parentView: AdapterView<*>) {
                // No es necesario hacer nada en este caso
            }
        })
    }

    private fun mostrarToast(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    private fun ModificarUser() {
        val userId = intent.getStringExtra("userId")
        val myRef = database.getReference("users").child(userId ?: "")

        // Realiza las modificaciones en la base de datos según tus necesidades
        myRef.child("nombre").setValue(Nombre.text.toString())
        myRef.child("apellidoPaterno").setValue(ApellidoP.text.toString())
        myRef.child("apellidoMaterno").setValue(ApellidoM.text.toString())
        myRef.child("nombreDirector").setValue(NombreDirector.text.toString())
        myRef.child("iglesia").setValue(Iglesias.selectedItem.toString())

        myRef.child("club").setValue(Club.text.toString())
        myRef.child("usuario").setValue(Usuario.text.toString())
        myRef.child("password").setValue(Password.text.toString())

    }
}
