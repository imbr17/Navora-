package com.example.navora

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ FIX STATUS BAR + SYSTEM UI BEHAVIOR
        WindowCompat.setDecorFitsSystemWindows(window, true)
        supportActionBar?.hide()
        setContentView(R.layout.activity_main)

        val startBtn = findViewById<Button>(R.id.btn)

        startBtn.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }
    }
}