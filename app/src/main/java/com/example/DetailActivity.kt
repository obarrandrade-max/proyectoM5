package com.example.proyectom5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectom5.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("name")
        val description = intent.getStringExtra("description")
        val image = intent.getIntExtra("image", 0)

        binding.detailTitle.text = name
        binding.detailDescription.text = description
        binding.detailImage.setImageResource(image)
    }
}