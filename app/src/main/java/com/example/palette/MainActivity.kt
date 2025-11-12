package com.example.palette

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.appbar)
        setSupportActionBar(toolbar)

        val items = arrayListOf(
            Tarjeta(R.drawable.image1),
            Tarjeta(R.drawable.image2),
            Tarjeta(R.drawable.image3),
            Tarjeta(R.drawable.image4),
            Tarjeta(R.drawable.image5),
            Tarjeta(R.drawable.image6),
            Tarjeta(R.drawable.image7),
            Tarjeta(R.drawable.image8)
        )

        val recView: RecyclerView = findViewById(R.id.recview)
        recView.setHasFixedSize(true)
        recView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        val adaptador = CardsAdapter(items)
        recView.adapter = adaptador
    }
}
