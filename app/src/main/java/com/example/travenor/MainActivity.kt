package com.example.travenor

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.travenor.activities.DetailsActivity
import com.example.travenor.activities.SearchActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainView = findViewById<View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnOpenSearch = findViewById<Button>(R.id.btnOpenSearch)
        val btnOpenDetails = findViewById<Button>(R.id.btnOpenDetails)

        btnOpenSearch.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }

        btnOpenDetails.setOnClickListener {
            val intent = Intent(this, DetailsActivity::class.java).apply {
                putExtra("OPEN_DETAILS_TITLE", "Niladri Reservoir")
                putExtra("OPEN_DETAILS_LOCATION", "Tekergat, Sunamgnj")
                putExtra("OPEN_DETAILS_IMAGE", R.drawable.img_details_hero)
            }
            startActivity(intent)
        }
    }
}