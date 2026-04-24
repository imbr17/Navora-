package com.example.navora

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.navora.adapter.ImageSliderAdapter
import com.example.navora.model.Place

@Suppress("DEPRECATION")
class ThirdActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()

        setContentView(R.layout.activity_detail)

        val imageSlider = findViewById<ViewPager2>(R.id.detailImage)
        val desc = findViewById<TextView>(R.id.detailDescription)
        val rating = findViewById<TextView>(R.id.detailRating)
        val price = findViewById<TextView>(R.id.detailPrice)
        val bookBtn = findViewById<Button>(R.id.bookNowButton)

        val data = intent.getSerializableExtra("data") as? Place

        if (data == null) {
            finish()
            return
        }

        // 🔥 DEBUG (IMPORTANT)
        android.util.Log.d("DEBUG", "Images size = ${data.images.size}")

        // 🔥 VIEWPAGER FIX
        imageSlider.apply {
            adapter = ImageSliderAdapter(data.images)
            clipToPadding = false
            clipChildren = false
            offscreenPageLimit = 3
        }

        desc.text = data.description
        rating.text = "⭐ ${data.rating}"
        price.text = "$ ${data.price} / person"

        bookBtn.setOnClickListener {
            startActivity(Intent(this, TripPlanActivity::class.java).apply {
                putExtra("place_name", data.title)
            })
        }
    }
}