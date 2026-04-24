package com.example.navora

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.navora.adapter.MyAdapter
import com.example.navora.viewmodel.PlaceViewModel

class SecondActivity : AppCompatActivity() {

    private lateinit var viewModel: PlaceViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ FIX STATUS BAR / UI LAYOUT ISSUE
        WindowCompat.setDecorFitsSystemWindows(window, true)
        supportActionBar?.hide()
        setContentView(R.layout.activity_second)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel = ViewModelProvider(this)[PlaceViewModel::class.java]

        // ✅ INIT ADAPTER ONCE
        adapter = MyAdapter(emptyList()) { item ->
            val intent = Intent(this, ThirdActivity::class.java)
            intent.putExtra("data", item)
            startActivity(intent)
        }

        recyclerView.adapter = adapter

        // ✅ UPDATE ONLY DATA (not adapter)
        viewModel.places.observe(this) { list ->
            adapter.updateList(list)
        }

        viewModel.loadPlaces()
    }
}