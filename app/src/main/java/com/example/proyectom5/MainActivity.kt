package com.example.proyectom5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.proyectom5.adapter.PlaceAdapter
import com.example.proyectom5.databinding.ActivityMainBinding
import com.example.proyectom5.model.Place

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val places = listOf(

            Place(
                "Torres del Paine",
                "Parque nacional en la Patagonia",
                R.drawable.paine
            ),

            Place(
                "San Pedro de Atacama",
                "Destino en el desierto de Atacama",
                R.drawable.atacama
            ),

            Place(
                "Isla de Pascua",
                "Famosa por los Moai",
                R.drawable.pascua
            )
        )

        val adapter = PlaceAdapter(places)

        binding.recyclerPlaces.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerPlaces.adapter = adapter
    }
}