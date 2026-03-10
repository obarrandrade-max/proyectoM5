package com.example.proyectom5.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.proyectom5.R
import com.example.proyectom5.model.Place

class PlaceViewModel : ViewModel() {

    private val _places = MutableLiveData<List<Place>>()
    val places: LiveData<List<Place>> = _places

    init {
        loadPlaces()
    }

    private fun loadPlaces() {

        val list = listOf(
            Place("Torres del Paine", "Parque nacional en la Patagonia", R.drawable.paine),
            Place("San Pedro de Atacama", "Desierto más árido del mundo", R.drawable.atacama),
            Place("Isla de Pascua", "Famosa por los Moai", R.drawable.pascua),
            Place("Valparaíso", "Ciudad puerto llena de arte", R.drawable.valparaiso)
        )

        _places.value = list
    }
}