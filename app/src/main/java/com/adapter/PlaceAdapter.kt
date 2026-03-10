package com.example.proyectom5.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectom5.DetailActivity
import com.example.proyectom5.databinding.ItemPlaceBinding
import com.example.proyectom5.model.Place

class PlaceAdapter(private val places: List<Place>) :
    RecyclerView.Adapter<PlaceAdapter.PlaceViewHolder>() {

    class PlaceViewHolder(val binding: ItemPlaceBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaceViewHolder {

        val binding = ItemPlaceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return PlaceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlaceViewHolder, position: Int) {

        val place = places[position]

        holder.binding.itemTitle.text = place.name
        holder.binding.itemImage.setImageResource(place.image)


        holder.itemView.setOnClickListener {

            val context = holder.itemView.context

            val intent = Intent(context, DetailActivity::class.java)

            intent.putExtra("name", place.name)
            intent.putExtra("description", place.description)
            intent.putExtra("image", place.image)

            context.startActivity(intent)

        }
    }

    override fun getItemCount() = places.size
}