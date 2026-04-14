package com.example.conquistadoresaplicacion

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class Login : AppCompatActivity() {
    private lateinit var database: DatabaseReference
    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Inicializar la referencia a la base de datos
        database = FirebaseDatabase.getInstance().reference

        // Inicializar las referencias a las vistas
        emailEditText = findViewById(R.id.TextCorreo)
        passwordEditText = findViewById(R.id.TextPassword)

        val Registro: Button = findViewById(R.id.CrearUsuario)
        Registro.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Login, RegistroConquistadores::class.java)
            startActivity(intent)
            finish()
        }

        val Logini: Button = findViewById(R.id.Login)
        Logini.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            val intent = Intent(this@Login, Login::class.java)
            startActivity(intent)
            finish()
        }

        val buttonLogin: Button = findViewById(R.id.btnModificar)
        buttonLogin.setOnClickListener {
            // Crear un Intent para cambiar a la segunda actividad (layout)
            //Toast.makeText(this, "Presionaste el botón login", Toast.LENGTH_SHORT).show()
            login()
        }
    }

    private fun login() {
        val email = emailEditText.text.toString()
        val password = passwordEditText.text.toString()

        // Mostrar los datos en Toast
        //Toast.makeText(this, "Email: $email", Toast.LENGTH_SHORT).show()
        //Toast.makeText(this, "Password: $password", Toast.LENGTH_SHORT).show()

        // Query the database for the user with the given email
        val query: Query = database.child("users").orderByChild("usuario").equalTo(email)
        query.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                if (dataSnapshot.exists()) {
                    for (userSnapshot in dataSnapshot.children) {
                        // Assuming the password is stored in the database (hashed or encrypted)
                        val storedPassword = userSnapshot.child("password").getValue(String::class.java)

                        if (storedPassword == password) {
                            // Passwords match, login successful
                            val userId = userSnapshot.key
                            val intent = Intent(this@Login, PerfilActivity::class.java)
                            intent.putExtra("userId", userId)
                            startActivity(  intent)
                            finish()
                        } else {
                            // Passwords don't match
                            showAuthenticationFailed()
                        }
                    }
                } else {
                    // User with the provided email not found
                    showAuthenticationFailed()
                }
            }

            override fun onCancelled(databaseError: DatabaseError) {
                // Handle error
                showAuthenticationFailed()
            }
        })
    }

    private fun showAuthenticationFailed() {
        Toast.makeText(this@Login, "Authentication failed.", Toast.LENGTH_SHORT).show()
    }
}
