package com.example.navora.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.navora.model.Place
import com.example.navora.repository.PlaceRepository

class PlaceViewModel : ViewModel() {

    private val repository = PlaceRepository()

    // Internal mutable data
    private val _places = MutableLiveData<List<Place>>()

    // External immutable LiveData
    val places: LiveData<List<Place>> = _places

    init {
        loadPlaces()
    }

    fun loadPlaces() {
        _places.value = repository.getPlaces()
    }

    fun refreshPlaces() {
        loadPlaces()
    }
}