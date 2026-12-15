package com.example.travenor

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class DetailsFragment : Fragment(R.layout.fragment_details) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBackDetails = view.findViewById<TextView>(R.id.btnBackDetails)
        val ivDetailImage = view.findViewById<ImageView>(R.id.ivDetailImage)
        val tvDetailTitle = view.findViewById<TextView>(R.id.tvDetailTitle)
        val tvDetailLocation = view.findViewById<TextView>(R.id.tvDetailLocation)
        val tvDetailDesc = view.findViewById<TextView>(R.id.tvDetailDesc)

        // Підставляємо дані з картки, на яку натиснули в HomeFragment
        arguments?.let { args ->
            args.getString("title")?.let { tvDetailTitle.text = it }

            val location = args.getString("location")
            val rating = args.getString("rating")
            if (location != null && rating != null) {
                tvDetailLocation.text = "$location • ★ $rating"
            } else if (location != null) {
                tvDetailLocation.text = location
            }

            args.getString("description")?.let { tvDetailDesc.text = it }

            val imageResId = args.getInt("imageResId", 0)
            if (imageResId != 0) {
                ivDetailImage.setImageResource(imageResId)
            }
        }

        // Надійне повернення назад при натисканні на кнопку "<"
        btnBackDetails.setOnClickListener {
            if (!findNavController().popBackStack()) {
                findNavController().navigate(R.id.homeFragment)
            }
        }
    }
}