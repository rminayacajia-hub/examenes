package com.example.examenes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Resultados : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultados)

        val nombre = intent.getStringExtra("nombre")
        val resultado = intent.getDoubleArrayExtra("resultados") ?: DoubleArray(5)


        var lbl_nombre = findViewById<TextView>(R.id.lbl_nombres)
        lbl_nombre.text = "Nombres: $nombre"

        var lbl_matematicas = findViewById<TextView>(R.id.lbl_matematicas)
        lbl_matematicas.text =String.format("Matamáticas: %.2f/10", resultado?.get(0))

        var lbl_ingles = findViewById<TextView>(R.id.lbl_ingles)
        lbl_ingles.text =String.format("Inglés: %.2f/10", resultado?.get(1))

        var lbl_informatica = findViewById<TextView>(R.id.lbl_informatica)
        lbl_informatica.text =String.format("Informática: %.2f/10", resultado?.get(2))

        var lbl_historia = findViewById<TextView>(R.id.lbl_historia)
        lbl_historia.text =String.format("Historia del Ecuador: %.2f/10", resultado?.get(3))


        var lbl_dispositivos= findViewById<TextView>(R.id.lbl_dispositivos)
        lbl_dispositivos.text =String.format("Dispositivos Móviles: %.2f/10", resultado?.get(4))

        var lbl_promedio = findViewById<TextView>(R.id.lbl_promedios)
        var promedio = resultado?.average()
        lbl_promedio.text =String.format("Promedio Generar: %.2f/10",promedio )

        val bt_menu = findViewById<Button>(R.id.btn_menu)
        bt_menu.setOnClickListener {
            finish()
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}