    package com.example.conquistadoresaplicacion

    import android.content.Intent
    import androidx.appcompat.app.AppCompatActivity
    import android.os.Bundle
    import android.view.View
    import android.widget.AdapterView
    import android.widget.ArrayAdapter
    import android.widget.Button
    import android.widget.EditText
    import android.widget.Spinner
    import android.widget.TextView
    import android.widget.Toast
    import com.google.firebase.auth.FirebaseAuth
    import com.google.firebase.database.FirebaseDatabase

    class RegistroConquistadores : AppCompatActivity() {
        private lateinit var auth: FirebaseAuth
        private lateinit var database: FirebaseDatabase
        private lateinit var Nombre: EditText
        private lateinit var ApellidoP: EditText
        private lateinit var ApellidoM: EditText
        private lateinit var NombreDirector: EditText
        private lateinit var Usuario: EditText
        private lateinit var Password: EditText
        private lateinit var Iglesias: Spinner
        private lateinit var Fechanacimiento: EditText
        private lateinit var Club: TextView
        private lateinit var Btn_Registrar: Button
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_registro_conquistadores)
            //moverse entre layouts
            val Registro: Button = findViewById(R.id.CrearUsuario)
            // En tu actividad
            configurarSpinner()



            Registro.setOnClickListener {
                // Crear un Intent para cambiar a la segunda actividad (layout)
                val intent = Intent(this@RegistroConquistadores, RegistroConquistadores::class.java)
                startActivity(intent)
                finish()
            }
            val Logini: Button = findViewById(R.id.Login)
            Logini.setOnClickListener {
                // Crear un Intent para cambiar a la segunda actividad (layout)
                val intent = Intent(this@RegistroConquistadores, Login::class.java)
                startActivity(intent)
                finish()
            }
            //registro de conquistadores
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



            val btnRegister: Button = findViewById(R.id.btnModificar)
            btnRegister.setOnClickListener {
                val iglesiaSeleccionada = Iglesias.selectedItem.toString()

                if (iglesiaSeleccionada == "Selecciona tu iglesia") {
                    Toast.makeText(this, "Por favor selecciona una iglesia", Toast.LENGTH_SHORT).show()
                } else {
                    // Muestra el club seleccionado al presionar el botón de registro
                    mostrarClubSeleccionado()

                    // Luego, realiza el registro del usuario
                    registerUser()
                }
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

        private fun registerUser() {
            // Obtener los valores de los campos
            val nombre = Nombre.text.toString()
            val ApellidoPaterno = ApellidoP.text.toString()
            val ApellidoMaterno = ApellidoM.text.toString()
            val nombreDirector = NombreDirector.text.toString()
            val usuario = Usuario.text.toString()
            val password = Password.text.toString()
            val iglesia = Iglesias.selectedItem.toString()  // Obtener el valor seleccionado del Spinner
            val fechaNacimiento = Fechanacimiento.text.toString()
            val club = Club.text.toString()
            Toast.makeText(this, password, Toast.LENGTH_SHORT).show()
            // Crear un usuario en Firebase Authentication
            auth.createUserWithEmailAndPassword(usuario, password)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        // Registro exitoso, obtenemos el UID del usuario
                        val userId = auth.currentUser?.uid

                        // Almacenar información adicional en la base de datos de Firebase
                        val userReference = database.reference.child("users").child(userId ?: "")
                        userReference.apply {
                            child("nombre").setValue(nombre)
                            child("apellidoPaterno").setValue(ApellidoPaterno)
                            child("apellidoMaterno").setValue(ApellidoMaterno)
                            child("nombreDirector").setValue(nombreDirector)
                            child("iglesia").setValue(iglesia)
                            child("fechaNacimiento").setValue(fechaNacimiento)
                            child("club").setValue(club)
                            child("usuario").setValue(usuario)
                            child("password").setValue(password)
                        }

                        Toast.makeText(this@RegistroConquistadores, "Registro exitoso", Toast.LENGTH_SHORT).show()

                        // Puedes redirigir a la siguiente actividad o realizar otras acciones aquí
                        val intent = Intent(this@RegistroConquistadores, Login::class.java)
                        startActivity(intent)
                    } else {
                        // Si el registro falla, muestra un mensaje al usuario
                        val errorMessage = task.exception?.message ?: "Error desconocido"
                        Toast.makeText(this@RegistroConquistadores, "Error en el registro: $errorMessage", Toast.LENGTH_SHORT).show()
                    }
                }
        }

    }