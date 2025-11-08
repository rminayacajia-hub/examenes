package com.example.examenes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class menu : AppCompatActivity() {
    var resultado = DoubleArray(5)
    var nombre: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)



        this.nombre = intent.getStringExtra("nombre").toString()
        this.resultado = intent.getDoubleArrayExtra("resultados") ?: DoubleArray(5)



        val bt_salir = findViewById<ImageButton>(R.id.bt_cancelar)
        bt_salir.setOnClickListener {
            finish()
        }

        var bt_nuevo = findViewById<Button>(R.id.bt_nuevo)
        bt_nuevo.setOnClickListener{
            resultado[0]=0.0
            resultado[1]=0.0
            resultado[2]=0.0
            resultado[3]=0.0
            resultado[4]=0.0
            Toast.makeText(this, "Se han reiniciado los resultados", Toast.LENGTH_SHORT).show()
        }

        var bt_resultado= findViewById<Button>(R.id.bt_resultados)
        bt_resultado.setOnClickListener{
            val f2 = Intent(this, Resultados::class.java)
            f2.putExtra("nombre", nombre)
            f2.putExtra("resultados", resultado)
            startActivity(f2)
        }

        var bt_matematicas = findViewById<Button>(R.id.bt_matematicas)
        bt_matematicas.setOnClickListener{
            val f3 = Intent(this, matematicas::class.java)
            f3.putExtra("nombre", nombre)
            f3.putExtra("resultados", resultado)
            startActivity(f3)


        }
        var bt_ingles = findViewById<Button>(R.id.bt_ingles)
        bt_ingles.setOnClickListener{
            val f4 = Intent(this, ingles::class.java)
            f4.putExtra("nombre", nombre)
            f4.putExtra("resultados", resultado)
            startActivity(f4)
        }
        var bt_historia = findViewById<Button>(R.id.bt_historia)
        bt_historia.setOnClickListener{
            val f5 = Intent(this, historia::class.java)
            f5.putExtra("nombre", nombre)
            f5.putExtra("resultados", resultado)
            startActivity(f5)
        }

        var bt_dispositivos = findViewById<Button>(R.id.bt_dispositivos)
        bt_dispositivos.setOnClickListener{
            val f6 = Intent(this, dispositivos::class.java)
            f6.putExtra("nombre", nombre)
            f6.putExtra("resultados", resultado)
            startActivity(f6)
        }

        var bt_informatica = findViewById<Button>(R.id.bt_informatica)
        bt_informatica.setOnClickListener{
            val f6 = Intent(this, informatica::class.java)
            f6.putExtra("nombre", nombre)
            f6.putExtra("resultados", resultado)
            startActivity(f6)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}