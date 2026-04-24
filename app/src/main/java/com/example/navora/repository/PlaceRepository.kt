package com.example.navora.repository

import com.example.navora.R
import com.example.navora.model.Place

class PlaceRepository {

    private val images = listOf(
        R.drawable.b1,
        R.drawable.b2,
        R.drawable.b3,
        R.drawable.b4,
        R.drawable.b5,
        R.drawable.b6,
        R.drawable.b7,
        R.drawable.eg1,
        R.drawable.eg2,
        R.drawable.eg3,
        R.drawable.jp,
        R.drawable.jp2,
        R.drawable.jp3,
        R.drawable.jp4,
        R.drawable.s1,
        R.drawable.s2,
        R.drawable.s3,
        R.drawable.s4,
        R.drawable.sw1,
        R.drawable.sw2,
        R.drawable.sw3,
        R.drawable.sw4
    )

    fun getPlaces(): List<Place> {
        return listOf(

            Place(
                title = "Bangladesh",
                description = "Experience the world's longest natural sea beach at Cox's Bazar.\n" +
                        "Enjoy breathtaking sunsets over the Bay of Bengal.\n" +
                        "Explore lush green villages and rivers.\n" +
                        "Taste delicious local seafood and traditional cuisine.\n" +
                        "A perfect blend of nature, culture, and simplicity.",
                rating = 4.0,
                price = 30,
                images = listOf(
                    images[0], images[1], images[2],
                    images[3], images[4], images[5], images[6]
                )
            ),

            Place(
                title = "Switzerland",
                description = "Discover stunning snow-covered Alps and peaceful valleys.\n" +
                        "Enjoy scenic train journeys through mountains.\n" +
                        "Experience world-class skiing and winter sports.\n" +
                        "Explore charming villages and crystal-clear lakes.\n" +
                        "A dream destination for nature lovers and adventurers.",
                rating = 4.8,
                price = 170,
                images = listOf(
                    images[18], images[19], images[20], images[21]
                )
            ),

            Place(
                title = "Japan",
                description = "Experience a unique blend of tradition and modern life.\n" +
                        "Walk through serene bamboo forests and temples.\n" +
                        "Enjoy cherry blossoms in spring.\n" +
                        "Taste authentic sushi and ramen.\n" +
                        "A country full of culture, technology, and beauty.",
                rating = 4.7,
                price = 70,
                images = listOf(
                    images[10], images[11], images[12], images[13]
                )
            ),

            Place(
                title = "Egypt",
                description = "Explore the ancient pyramids of Giza.\n" +
                        "Cruise along the historic Nile River.\n" +
                        "Discover fascinating history and pharaohs.\n" +
                        "Experience vast golden deserts.\n" +
                        "A land of mystery, history, and timeless wonders.",
                rating = 4.3,
                price = 50,
                images = listOf(
                    images[7], images[8], images[9]
                )
            ),

            Place(
                title = "Spain",
                description = "Enjoy vibrant city life and rich culture.\n" +
                        "Relax on beautiful Mediterranean beaches.\n" +
                        "Explore historic architecture and landmarks.\n" +
                        "Taste world-famous Spanish cuisine.\n" +
                        "A lively destination full of art, music, and passion.",
                rating = 4.6,
                price = 58,
                images = listOf(
                    images[14], images[15], images[16], images[17]
                )
            )
        )
    }
}