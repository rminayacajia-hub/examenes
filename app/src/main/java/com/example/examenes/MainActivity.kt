package com.example.examenes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        var bt_confirmar= findViewById<Button>(R.id.bt_ingresar)
        bt_confirmar.setOnClickListener{
            var txt_nombre= findViewById<EditText>(R.id.txtNombre)
            val nombre = txt_nombre.text.toString()
            val f1 = Intent(this, menu::class.java)
            f1.putExtra("nombre", nombre)
            startActivity(f1)
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}