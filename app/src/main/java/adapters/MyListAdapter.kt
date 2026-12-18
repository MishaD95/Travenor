package com.example.travenor.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import com.example.travenor.R

class MyListAdapter(
    private val context: Context,
    private val titles: List<String>,
    private val onDetailsClick: (String, String, Int) -> Unit
) : BaseAdapter() {

    private val locations = listOf(
        "Tekergat, Sunamgnj",
        "Cox's Bazar, Bangladesh",
        "Saint Martin, Bangladesh",
        "Sajek Valley, Rangamati",
        "Bandarban, Bangladesh",
        "Sylhet, Bangladesh"
    )

    private val prices = listOf(
        "$894/",
        "$750/",
        "$620/",
        "$540/",
        "$690/",
        "$810/"
    )

    private val images = listOf(
        R.drawable.img_details_hero,
        R.drawable.img_gallery_1,
        R.drawable.img_gallery_2,
        R.drawable.img_gallery_3,
        R.drawable.img_gallery_4,
        R.drawable.img_gallery_5
    )

    override fun getCount(): Int = titles.size

    override fun getItem(position: Int): Any = titles[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.list_item, parent, false)

        val ivPlaceThumb = view.findViewById<ImageView>(R.id.ivPlaceThumb)
        val editTextTitle = view.findViewById<EditText>(R.id.EditText1)
        val tvSubLocation = view.findViewById<TextView>(R.id.tvPlaceSubLocation)
        val btnPrice = view.findViewById<Button>(R.id.Button2)
        val btnDetails = view.findViewById<Button>(R.id.Button1)

        val title = titles[position]
        val location = locations[position % locations.size]
        val price = prices[position % prices.size]
        val imageResId = images[position % images.size]

        editTextTitle.setText(title)
        tvSubLocation.text = location
        btnPrice.text = price
        ivPlaceThumb.setImageResource(imageResId)

        btnDetails.setOnClickListener {
            onDetailsClick(title, location, imageResId)
        }

        return view
    }
}