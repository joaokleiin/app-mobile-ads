package com.example.controlefinanceiropessoal

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var recyclerGastos: RecyclerView
    lateinit var btnAdicionar: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        val lista = listOf(
            Gasto("Mercado", 50.0),
            Gasto("Gasolina", 100.0),
            Gasto("Lanche", 20.0)
        )

        val adapter = GastoAdapter(lista)
        recyclerGastos.adapter = adapter

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerGastos = findViewById(R.id.recyclerGastos)
        btnAdicionar = findViewById(R.id.btnAdicionar)

        recyclerGastos.layoutManager = LinearLayoutManager(this)

        btnAdicionar.setOnClickListener {
            // depois vamos abrir tela de cadastro
        }
    }
}