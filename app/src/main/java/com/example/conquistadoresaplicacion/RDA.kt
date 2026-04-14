package com.example.conquistadoresaplicacion

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RDA : AppCompatActivity() {
    private lateinit var LienarLayoutAlivio: LinearLayout
    private lateinit var Ah: Button
    private lateinit var Ah_info: Button
    private lateinit var Ah_test: Button
    private lateinit var Ah_Videos: Button
    private lateinit var ActiviAlivio: LinearLayout
    private lateinit var Aa: Button
    private lateinit var Aa_info: Button
    private lateinit var Aa_test: Button
    private lateinit var Aa_Videos: Button
    // Expande a 108 dp
    private val altoExpandido =108

    // Contrae a 58 dp
    private val altoContraido = 58
    private var alturaAumentada = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rda)
        val userId = intent.getStringExtra("userId")
        val ID = userId
        Toast.makeText(this, "UserId: $userId", Toast.LENGTH_SHORT).show()
        LienarLayoutAlivio = findViewById(R.id.AlivioLaoyut)
        ActiviAlivio = findViewById(R.id.AlivioActividades)
        Ah_info = findViewById(R.id.btn_info)
        Ah_info.setOnClickListener {
            val intent = Intent(this@RDA, Aliviodelhambre::class.java)
            startActivity(intent)
        }
        Ah_test = findViewById(R.id.btn_test)
        Ah_test.setOnClickListener {
            val intent = Intent(this@RDA, AlivioTest::class.java)
            startActivity(intent)
            intent.putExtra("userId", userId)
            startActivity(intent)
            finish()
        }
        Ah = findViewById(R.id.AH)
        Ah.setOnClickListener {
            if (!alturaAumentada) {
                alturaAumentada = true
                val nuevoAlto = LienarLayoutAlivio.height + 95
                actualizarTamanio(nuevoAlto)
            }
        }
        Ah_Videos = findViewById(R.id.AlivioHambreVideos)
        Ah_Videos.setOnClickListener {
            val intent = Intent(this@RDA, VideosAlivioambre::class.java)
            startActivity(intent)
        }
    }

    private fun actualizarTamanio(alto: Int) {
        val layoutParams = LienarLayoutAlivio.layoutParams
        val layoutParams1 = ActiviAlivio.layoutParams
        layoutParams.height = alto
        layoutParams1.height = alto
        LienarLayoutAlivio.layoutParams = layoutParams
    }
}
