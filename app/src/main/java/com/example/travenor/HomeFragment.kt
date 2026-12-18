package com.example.travenor

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Робимо слово "world!" помаранчевим і жирним
        val tvExploreTitle = view.findViewById<TextView>(R.id.tvExploreTitle)
        val fullText = "Explore the\nBeautiful world!"
        val spannable = SpannableString(fullText)
        val startIndex = fullText.indexOf("world!")
        val endIndex = startIndex + "world!".length

        spannable.setSpan(
            ForegroundColorSpan(Color.parseColor("#FF7029")),
            startIndex,
            endIndex,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        spannable.setSpan(
            StyleSpan(Typeface.BOLD),
            startIndex,
            endIndex,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        tvExploreTitle.text = spannable

        // Налаштування горизонтального списку локацій
        val rvDestinations = view.findViewById<RecyclerView>(R.id.rvDestinations)
        rvDestinations.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        val destinations = listOf(
            DestinationItem(
                title = "Niladri Reservoir",
                location = "Tekergat, Sunamgnj",
                rating = "4.7",
                description = "You will get a complete travel package on the beaches. Packages in the form of airline tickets, recommended Hotel rooms, Transportation, Have you ever been on holiday to the Greek ETC...",
                imageResId = R.drawable.dest_niladri
            ),
            DestinationItem(
                title = "Casa Las Tirtugas",
                location = "Av Damero, Mexico",
                rating = "4.8",
                description = "Beautiful coastal resort with crystal clear water, private beaches and full board accommodation for your perfect vacation.",
                imageResId = R.drawable.dest_darma
            )
        )

        val adapter = DestinationAdapter(destinations) { item ->
            val bundle = Bundle().apply {
                putString("title", item.title)
                putString("location", item.location)
                putString("rating", item.rating)
                putString("description", item.description)
                putInt("imageResId", item.imageResId)
            }
            findNavController().navigate(R.id.detailsFragment, bundle)
        }
        rvDestinations.adapter = adapter

        // Клік на аватар/ім'я у шапці -> відкриває UsersFragment
        view.findViewById<ImageView>(R.id.ivUserAvatar).setOnClickListener {
            findNavController().navigate(R.id.usersFragment)
        }
        view.findViewById<TextView>(R.id.tvUserNameHeader).setOnClickListener {
            findNavController().navigate(R.id.usersFragment)
        }

        // Клік на "View all" -> відкриває DetailsFragment
        view.findViewById<TextView>(R.id.tvViewAll).setOnClickListener {
            findNavController().navigate(R.id.detailsFragment)
        }
    }
}