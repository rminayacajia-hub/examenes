package com.example.examenes

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.collections.toDoubleArray

class matematicas : AppCompatActivity() {
    var total: Double=0.0
    var buenas: Int =0
    var malas: Int =0
    var resultado = DoubleArray(5)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_matematicas)

        val nombre = intent.getStringExtra("nombre")
        resultado = intent.getDoubleArrayExtra("resultados") ?: DoubleArray(5)


        var bt_menu= findViewById<Button>(R.id.bt_menu)
        bt_menu.setOnClickListener {
            var fmenu = Intent(this, menu::class.java)
            resultado?.set(0,total)
            fmenu.putExtra("nombre", nombre)
            fmenu.putExtra("resultados", resultado)

            finish()
            startActivity(fmenu)

        }
        var bt_enviar = findViewById<Button>(R.id.bt_enviar)
        bt_enviar.setOnClickListener {
            calcular()
            var ly_preguntas = findViewById<LinearLayout>(R.id.ly_preguntas)
            ly_preguntas.visibility = View.GONE


            var lbl_resultado = findViewById<TextView>(R.id.lbl_resultados)
            lbl_resultado.setText("Resultados matemáticas\n\n\n\nBuenas: $buenas\n\nMalas: $malas\n\nNota: $total")

            bt_menu.visibility = View.VISIBLE
            bt_enviar.visibility = View.GONE
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun calcular(){
        var p1_correcta = findViewById<CheckBox>(R.id.ck_p1_correcta)
        var p2_correcta = findViewById<CheckBox>(R.id.ck_p2_correcta)
        var p3_correcta = findViewById<CheckBox>(R.id.ck_p3_correcta)
        var p4_correcta = findViewById<CheckBox>(R.id.ck_p4_correcta)




        if (p1_correcta.isChecked() ) {
            total++

        }
        else{
            malas++
        }
        if (p2_correcta.isChecked() ) {
            total++

        }else{
            malas++
        }

        if (p3_correcta.isChecked() ) {
            total++

        }else{
            malas++
        }

        if (p4_correcta.isChecked() ) {
            total++

        }else{
            malas++
        }

        buenas=total.toInt()
        total=total * 2.5
        resultado?.set(0,total)


    }
}