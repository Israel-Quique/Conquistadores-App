package com.example.conquistadoresaplicacion
import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast
import com.google.firebase.database.FirebaseDatabase

class AlivioTest : AppCompatActivity() {
    var puntos = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alivio_test)
        val userId = intent.getStringExtra("userId")
        val ID = userId
        val especialidad = "Especialidad de alivio del hambre"
        Toast.makeText(this, "UserId: $userId", Toast.LENGTH_SHORT).show()
        val Pregunta1: CheckBox = findViewById(R.id.r1S)
        val Pregunta2: CheckBox = findViewById(R.id.r2N) // Corregido el ID
        val Pregunta3: CheckBox = findViewById(R.id.r3N) // Corregido el ID
        val Pregunta4: CheckBox = findViewById(R.id.r4S) // Corregido el ID
        val Pregunta5: CheckBox = findViewById(R.id.r5S) // Corregido el ID
        val Enviar: Button = findViewById(R.id.Btn_Enviar)

        // Configura el escuchador para el CheckBox
        Pregunta1.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                puntos += 25
            }
        }
        Pregunta2.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                puntos += 25
            }
        }
        Pregunta3.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                puntos += 25
            }
        }
        Pregunta4.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                puntos += 25
            }
        }
        Pregunta5.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                puntos += 25
            }
        }

        Enviar.setOnClickListener {
            val intent = Intent(this@AlivioTest, Especialidad::class.java)
            Toast.makeText(this, "El puntaje que saco es $puntos", Toast.LENGTH_SHORT).show()

            // Verificación de nulabilidad antes de llamar a guardarDatosEnFirebase
            if (ID != null) {
                guardarDatosEnFirebase(ID, puntos, especialidad)
            } else {
                // Manejar el caso en que ID sea nulo
                Toast.makeText(this, "Error: ID es nulo", Toast.LENGTH_SHORT).show()
            }
            intent.putExtra("userId", userId)
            startActivity(intent)
            finish()
        }
    }
    private fun guardarDatosEnFirebase(idUsuario: String, puntos: Int, especialidad: String) {
        // Obtén una referencia a la base de datos
        val database = FirebaseDatabase.getInstance()

        // Obtén una referencia a la ubicación en la base de datos donde deseas almacenar los datos
        val referenciaDatos = database.getReference("puntajes")

        // Crea un objeto que representa los datos que deseas agregar
        val datos = hashMapOf(
            "id_usuario" to idUsuario,
            "puntaje" to puntos,
            "especialidad" to especialidad
        )

        // Agrega los datos a la ubicación en la base de datos
        referenciaDatos.push().setValue(datos)
    }
}
