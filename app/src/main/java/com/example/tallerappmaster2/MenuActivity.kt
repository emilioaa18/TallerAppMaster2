package com.example.tallerappmaster2

import android.os.Bundle
import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.card.MaterialCardView

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)


        val carCalculadora: MaterialCardView = findViewById(R.id.carCalculadora)
        val carPromedio: MaterialCardView = findViewById(R.id.carPromedio)
        val carConversor: MaterialCardView = findViewById(R.id.carConversor)
        val carPropinas: MaterialCardView = findViewById(R.id.carPropinas)


        carCalculadora.setOnClickListener { navigatetoCalculadora() }
        carPromedio.setOnClickListener { navigatetoPromedio() }
        carConversor.setOnClickListener { navigatetoConversor() }
        carPropinas.setOnClickListener { navigatetoPropinas() }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

private fun MenuActivity.navigatetoCalculadora(){
    val intent = Intent(this, CalculadoraActivity::class.java)
    startActivity(intent)
}

private fun MenuActivity.navigatetoPromedio(){
    val intent = Intent(this, PromedioActivity::class.java)
    startActivity(intent)
}

private fun MenuActivity.navigatetoConversor(){
    val intent = Intent(this, ConversorActivity::class.java)
    startActivity(intent)
}

private fun MenuActivity.navigatetoPropinas(){
    val intent = Intent(this, PropinasActivity::class.java)
    startActivity(intent)
}