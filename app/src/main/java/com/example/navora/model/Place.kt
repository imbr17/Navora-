package com.example.navora.model

import java.io.Serializable

data class Place(
    val title: String,
    val description: String,
    val rating: Double,
    val price: Int,
    val images: List<Int>
) : Serializable