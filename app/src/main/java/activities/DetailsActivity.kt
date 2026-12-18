package com.example.travenor.activities

import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.travenor.R

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fragment_details)

        val ivDetailImage = findViewById<ImageView>(R.id.ivDetailImage)
        val btnBackDetails = findViewById<TextView>(R.id.btnBackDetails)
        val btnBookmarkDetails = findViewById<ImageButton>(R.id.btnBookmarkDetails)
        val tvDetailTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvDetailLocation = findViewById<TextView>(R.id.tvDetailLocation)
        val tvDetailShortLoc = findViewById<TextView>(R.id.tvDetailShortLoc)
        val tvDetailRating = findViewById<TextView>(R.id.tvDetailRating)
        val tvDetailPrice = findViewById<TextView>(R.id.tvDetailPrice)
        val tvDetailDesc = findViewById<TextView>(R.id.tvDetailDesc)
        val btnBookNow = findViewById<Button>(R.id.btnBookNow)

        val title = intent.getStringExtra("OPEN_DETAILS_TITLE") ?: "Niladri Reservoir"
        val loc = intent.getStringExtra("OPEN_DETAILS_LOCATION") ?: "Tekergat, Sunamgnj"
        val imageResId = intent.getIntExtra("OPEN_DETAILS_IMAGE", 0)

        tvDetailTitle.text = title
        tvDetailLocation.text = loc
        tvDetailShortLoc.text = loc.substringBefore(",")
        tvDetailRating.text = "4.7"
        tvDetailPrice.text = "$59/"

        if (imageResId != 0) {
            ivDetailImage.setImageResource(imageResId)
        }

        val fullText = "You will get a complete travel package on the beaches. Packages in the form of airline tickets, recommended Hotel rooms, Transportation, Have you ever been on holiday to the Greek ETC... Read More"
        val spannable = SpannableString(fullText)
        val startIndex = fullText.indexOf("Read More")
        if (startIndex != -1) {
            spannable.setSpan(
                ForegroundColorSpan(Color.parseColor("#FF7029")),
                startIndex,
                fullText.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        tvDetailDesc.text = spannable

        btnBackDetails.setOnClickListener {
            finish()
        }

        btnBookmarkDetails.setOnClickListener {
            Toast.makeText(this, "Додано до закладок: $title", Toast.LENGTH_SHORT).show()
        }

        btnBookNow.setOnClickListener {
            Toast.makeText(this, "Бронювання туру: $title", Toast.LENGTH_SHORT).show()
        }
    }
}